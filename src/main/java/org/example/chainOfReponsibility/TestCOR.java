package org.example.chainOfReponsibility;

public class TestCOR {

    public static void main(String[] agrs){
        File file= null;
        Handler textHandler = new TextFileHandler("Text Handler");
        Handler docsHanlder = new DocsHandler("Doc Handler");
        Handler audioHandler = new AudioHandler("audio handler");

        textHandler.setHandler(docsHanlder);
        docsHanlder.setHandler(audioHandler);

        file= new File("abc.docs", "docs", "C:");
        textHandler.process(file);


        file= new File("abc.text", "text", "C:");
        textHandler.process(file);


        file= new File("abc.audio", "audio", "C:");
        textHandler.process(file);
    }
}

/*
It creates chain of classes and one class either process it or forward to
next handler
if one can't handle it pass to another till it reaches to all members of
chain
Just like did in L&T but organised
**/
