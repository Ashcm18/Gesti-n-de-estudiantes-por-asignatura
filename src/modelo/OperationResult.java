package modelo;

public class OperationResult {
    public String message;
    public boolean success;
    public Object data;

    public OperationResult(String message, boolean success, Object data) {
        this.message = message;
        this.success = success;
        this.data = data;
    }
}