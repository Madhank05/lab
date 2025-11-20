import com.sun.net.httpserver.*;
import java.io.*;
import java.net.*;
public class FileServer{
    private static final String UPLOAD_DIR="uploads";
    public static void main(String[] args) throws Exception{
    File upload_dir=new File(UPLOAD_DIR);
    if(!upload_dir.exists()){
        upload_dir.mkdir();
    }
    HttpServer server=HttpServer.create(new InetSocketAddress(8000),0);
    System.out.println("Server started\n");

    server.createContext("/upload",new UploadHandler());
    server.createContext("/download",new DownloadHandler());
    server.setExecutor(null);
    server.start();

    }

    static class UploadHandler implements HttpHandler{
        @Override
        public void handle(HttpExchange exchange) throws IOException{
        if("POST".equals(exchange.getRequestMethod())){
            InputStream input=exchange.getRequestBody();
            FileOutputStream fos=new FileOutputStream(UPLOAD_DIR+"/uploaded.txt");
            byte buffer[]=new byte[1024];
            int bytesRead;
            while((bytesRead=input.read(buffer))!=-1){
                fos.write(buffer,0,bytesRead);
            }
            fos.close();
            input.close();
            String response="uploaded successfully";
            exchange.sendResponseHeaders(200,response.length());
            OutputStream os=exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        }
        }
    }
    static class DownloadHandler implements HttpHandler{
        @Override
        public void handle(HttpExchange exchange) throws IOException{
File file=new File(UPLOAD_DIR+"/uploaded.txt");
if(file.exists()){
exchange.getResponseHeaders().add("Content-Disposition","attachment; filename=download.txt");
exchange.sendResponseHeaders(200,file.length());
OutputStream os=exchange.getResponseBody();
FileInputStream fis=new FileInputStream(file);
byte buffer[]=new byte[1024];
int bytesRead;
while((bytesRead=fis.read(buffer))!=-1){
    os.write(buffer,0,bytesRead);
}

os.close();
fis.close();
        }}
    }
}