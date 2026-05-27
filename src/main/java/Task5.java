import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;



public class Task5 {

    public class DocumentValidator {

        private static final Logger logger = LoggerFactory.getLogger(DocumentValidator.class);

        public ValidationResult validate(Document doc) {

            try {

                if (doc == null) {

                    // FIX: Use IllegalArgumentException for expected validation failure
                    throw new IllegalArgumentException("Document is null");
                }

                String content = doc.extractContent();

                if (content == null || content.isEmpty()) {

                    // FIX: Use IllegalArgumentException for expected validation failure
                    throw new IllegalArgumentException("Empty content");
                }

                return runValidationRules(content);

            } catch (IllegalArgumentException e) {

                // FIX: Replace printStackTrace() with proper SLF4J logging
                // for expected validation failures without flooding logs
                logger.warn("Validation failed: {}", e.getMessage());

                // FIX: Return failed ValidationResult instead of null
                // to avoid NullPointerException in caller
                return ValidationResult.invalid(e.getMessage());

            } catch (Exception e) {

                // FIX: Log unexpected runtime/system errors separately
                logger.error("Unexpected error during validation", e);

                return ValidationResult.invalid(
                        "Unexpected validation error");
            }
        }

        public void validateBatch(List<Document> docs) {

            for (Document doc : docs) {

                try {

                    ValidationResult r = validate(doc);

                    // FIX: Prevent NullPointerException before calling isValid()
                    if (r != null && r.isValid()) {
                        saveResult(r);
                    }

                } catch (Exception e) {

                    // FIX: Do not swallow exceptions silently
                    logger.error("Batch validation failed", e);
                }
            }
        }

        private ValidationResult runValidationRules(String content) {
            return null;
        }

        private void saveResult(ValidationResult r) {
        }
    }
}