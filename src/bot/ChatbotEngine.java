package bot;


import java.util.*;


public class ChatbotEngine {



    private NLPProcessor nlp;

    private TrainingManager training;




    public ChatbotEngine(){


        nlp =
                new NLPProcessor();


        training =
                new TrainingManager();


    }




    public String getResponse(String input){


        String cleaned =
                nlp.cleanText(input);


        String[] words =
                cleaned.split(" ");



        for(String word : words){


            String answer =
                    training.getAnswer(word);



            if(answer != null){

                return answer;

            }

        }


        return "I am learning. Can you ask me differently?";

    }




}