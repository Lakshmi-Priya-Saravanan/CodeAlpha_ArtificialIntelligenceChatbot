package ui;


import bot.ChatbotEngine;
import model.ChatMessage;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class ChatDashboard extends JFrame {


    private JTextArea chatArea;

    private JTextField inputField;

    private JButton sendButton;

    private JButton clearButton;
    private JButton saveButton;


    private ChatbotEngine bot;



    // Colors

    private final Color BACKGROUND =
            new Color(18,18,18);

    private final Color PANEL =
            new Color(35,35,35);

    private final Color USER =
            new Color(52,152,219);

    private final Color BOT =
            new Color(46,204,113);




    public ChatDashboard(){


        bot =
                new ChatbotEngine();



        setTitle(
                "IntelliBot AI Assistant"
        );


        setSize(
                900,
                650
        );


        setLocationRelativeTo(null);


        setDefaultCloseOperation(
                EXIT_ON_CLOSE
        );



        createUI();


        setVisible(true);

    }






    private void createUI(){



        setLayout(
                new BorderLayout()
        );



        getContentPane()
                .setBackground(
                        BACKGROUND
                );



        // HEADER


        JLabel title =
                new JLabel(
                        "🤖 IntelliBot AI Chatbot",
                        SwingConstants.CENTER
                );


        title.setForeground(Color.WHITE);


        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        28
                )
        );


        title.setBorder(
                BorderFactory
                        .createEmptyBorder(
                                15,
                                10,
                                15,
                                10
                        )
        );



        add(
                title,
                BorderLayout.NORTH
        );







        // CHAT AREA


        chatArea =
                new JTextArea();


        chatArea.setEditable(false);


        chatArea.setBackground(
                PANEL
        );


        chatArea.setForeground(
                Color.WHITE
        );


        chatArea.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        16
                )
        );



        chatArea.setLineWrap(true);


        chatArea.setWrapStyleWord(true);



        JScrollPane scroll =
                new JScrollPane(
                        chatArea
                );


        add(
                scroll,
                BorderLayout.CENTER
        );







        // INPUT PANEL


        JPanel inputPanel =
                new JPanel(
                        new BorderLayout(10,10)
                );


        inputPanel.setBackground(
                BACKGROUND
        );



        inputField =
                new JTextField();



        inputField.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        16
                )
        );



        sendButton =
                new JButton(
                        "SEND"
                );


        clearButton =
                new JButton(
                        "CLEAR"
                );


        saveButton =
                new JButton(
                        "SAVE CHAT"
                );


        sendButton.setBackground(
                USER
        );


        sendButton.setForeground(
                Color.WHITE
        );



        sendButton.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        14
                )
        );

        sendButton.setBackground(USER);
        sendButton.setForeground(Color.WHITE);


        clearButton.setBackground(
                new Color(231,76,60)
        );

        clearButton.setForeground(
                Color.WHITE
        );


        saveButton.setBackground(
                new Color(155,89,182)
        );

        saveButton.setForeground(
                Color.WHITE
        );



        inputPanel.add(
                inputField,
                BorderLayout.CENTER
        );


        JPanel buttonPanel =
                new JPanel();


        buttonPanel.add(sendButton);

        buttonPanel.add(clearButton);

        buttonPanel.add(saveButton);



        inputPanel.add(
                buttonPanel,
                BorderLayout.EAST
        );



        add(
                inputPanel,
                BorderLayout.SOUTH
        );



        setupActions();



        addMessage(
                "BOT",
                "Hello , I am IntelliBot. Ask me anything!"
        );

    }









    private void setupActions(){


        sendButton.addActionListener(
                e -> sendMessage()
        );


        inputField.addActionListener(
                e -> sendMessage()
        );



        clearButton.addActionListener(
                e ->
                        chatArea.setText("")
        );



        saveButton.addActionListener(
                e ->
                        saveChat()
        );


    }









    private void sendMessage(){


        String text =
                inputField
                        .getText()
                        .trim();



        if(text.isEmpty())
            return;



        addMessage(
                "YOU",
                text
        );



        inputField.setText("");



        addMessage(
                "BOT",
                "Typing..."
        );



        Timer timer =
                new Timer(
                        1200,
                        e -> {


                            chatArea.setText(
                                    chatArea.getText()
                                            .replace(
                                                    "BOT : Typing...",
                                                    ""
                                            )
                            );


                            String reply =
                                    bot.getResponse(
                                            text
                                    );


                            addMessage(
                                    "BOT",
                                    reply
                            );


                        }
                );


        timer.setRepeats(false);

        timer.start();


    }









    private void addMessage(
            String sender,
            String message
    ){


        if(sender.equals("YOU")){


            chatArea.append(
                    "\n\nYOU 👤 : "
                            +
                            message
            );


        }
        else{


            chatArea.append(
                    "\n\nBOT  : "
                            +
                            message
            );

        }



        chatArea.setCaretPosition(
                chatArea.getDocument()
                        .getLength()
        );


    }


    private void saveChat(){


        try{


            java.io.PrintWriter writer =
                    new java.io.PrintWriter(
                            "Chat_History.txt"
                    );


            writer.print(
                    chatArea.getText()
            );


            writer.close();



            JOptionPane.showMessageDialog(
                    this,
                    "Chat saved successfully"
            );



        }catch(Exception e){


            JOptionPane.showMessageDialog(
                    this,
                    "Save failed"
            );


        }


    }





}