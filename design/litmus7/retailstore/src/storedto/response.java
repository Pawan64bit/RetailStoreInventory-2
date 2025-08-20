package storedto;

public class response<T> {
    private String status;
    private String message;
    private T data;

    public response() {
    }

    public response(int statuscode, String message, T data) {
        this.status = String.valueOf(statuscode);
        this.message = message;
        this.data = data;
    }

    public response(int statuscode, String message ) {
        this.status = String.valueOf(statuscode);
        this.message = message;
    }
    
}
