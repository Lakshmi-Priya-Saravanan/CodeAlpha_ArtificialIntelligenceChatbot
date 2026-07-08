package bot;


import java.util.HashMap;


public class KnowledgeBase {



    private HashMap<String,String> answers =
            new HashMap<>();



    public KnowledgeBase(){


        answers.put(
                "hello",
                "Hello , I am IntelliBot. How can I assist you?"
        );


        answers.put(
                "name",
                "I am IntelliBot, your AI assistant "
        );



        answers.put(
                "java",
                "Java is a powerful object-oriented programming language."
        );



        answers.put(
                "internship",
                "Internships help you gain practical industry experience."
        );



        answers.put(
                "bye",
                "Goodbye! Have a great day!"
        );


    }



    public String getAnswer(
            String key
    ){

        return answers.get(key);

    }



    public boolean contains(
            String key
    ){

        return answers.containsKey(key);

    }



}