package org.example.chainOfReponsibility;

public class AudioHandler implements Handler{
    private Handler handler;
    private String handlerName;

    public AudioHandler(String handlerName){
        this.handlerName= handlerName;
    }

    @Override
    public void setHandler(Handler handler) {
        this.handler= handler;
    }

    @Override
    public void process(File file) {
        if(file.getFileType().equals("audio")){
            System.out.println("Processing the file...");
        } else if(handler!=null){
            System.out.println("Send the file to the next handler :"+ handler.getHandlerName());
            handler.process(file);
        } else{
            System.out.println("File not supported");
        }
    }

    @Override
    public String getHandlerName() {
        return handlerName;
    }
}
