public class ValidationResult {

    private boolean valid;

    public boolean isValid() {
        return valid;
    }

    public static ValidationResult invalid(String msg) {
        ValidationResult r = new ValidationResult();
        r.valid = false;
        return r;
    }
}