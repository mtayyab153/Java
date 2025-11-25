public class Browser {
    public void navigate(String address){
        String ip = findIpAddress(address);
        String html = sendHttpRequest(ip);
        System.out.println(html);
    }

    private String  findIpAddress(String address) {
        return "182.34.5";
    }

    private String sendHttpRequest(String ip){
        return "HTML";
    }
}
