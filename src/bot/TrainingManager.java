package bot;


import java.io.*;
import java.util.*;


public class TrainingManager {


    private HashMap<String,List<String>> data =
            new HashMap<>();



    public TrainingManager(){

        loadData();

    }




    private void loadData(){


        data.put(
                "hello",
                Arrays.asList(
                        "Hello! I am IntelliBot. How can I help?",
                        "Hi! Nice to meet you."
                )
        );


        data.put(
                "java",
                Arrays.asList(
                        "Java is an object oriented programming language.",
                        "Java is used for desktop, web and Android applications."
                )
        );


        data.put(
                "ai",
                Arrays.asList(
                        "AI allows machines to learn and make decisions."
                )
        );


        data.put(
                "internship",
                Arrays.asList(
                        "Internships provide real world experience."
                )
        );


        data.put(
                "bye",
                Arrays.asList(
                        "Goodbye! Have a great day."
                )
        );


    }




    public String getAnswer(
            String keyword
    ){


        if(data.containsKey(keyword)){


            List<String> answers =
                    data.get(keyword);



            Random random =
                    new Random();



            return answers.get(
                    random.nextInt(
                            answers.size()
                    )
            );

        }


        return null;

    }



    public void addTraining(
            String question,
            String answer
    ){

        data.put(
                question,
                List.of(answer)
        );

    }


}