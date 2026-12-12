package org.example.chainOfReponsibility;

public class TextFileHandler implements Handler{
    private Handler handler;
    private String handleName;

    public TextFileHandler(String handleName){
        this.handleName= handleName;
    }

    @Override
    public void setHandler(Handler handler) {
        this.handler= handler;
    }

    @Override
    public void process(File file) {
        if(file.getFileType().equals("text")){
            System.out.println("Process and save file...");
        } else if(handler!=null){
            System.out.println("Send to process to "+ handler.getHandlerName());
            handler.process(file);
        } else{
            System.out.println("File not Supported");
        }
    }

    @Override
    public String getHandlerName() {
        return handleName;
    }
}
