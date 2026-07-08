package bot;


import java.util.*;


public class NLPProcessor {



    public String cleanText(
            String text
    ){

        return text
                .toLowerCase()
                .replaceAll(
                        "[^a-z ]",
                        ""
                )
                .trim();

    }



    public List<String> tokenize(
            String text
    ){

        return Arrays.asList(
                cleanText(text)
                        .split(" ")
        );

    }



    public boolean containsKeyword(
            String message,
            String keyword
    ){

        return cleanText(message)
                .contains(keyword);

    }

}