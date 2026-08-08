import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class Task5 {

    private static final Logger logger =
            LoggerFactory.getLogger(Task5.class);

    public ValidationResult validate(Document doc) {
        try {
            if (doc == null) {
                // FIX: Null is an expected validation failure and should not
                // be treated as an unexpected runtime exception.
                return createValidationFailure("Document is null");
            }

            String content = doc.extractContent();

            if (content.isEmpty()) {
                // FIX: Empty content is an expected validation failure.
                // It should not generate a stack trace.
                return createValidationFailure("Empty content");
            }

            return runValidationRules(content);

        } catch (Exception e) {
            // FIX: Replace printStackTrace() with SLF4J logging.
            // Unexpected runtime failures should retain their stack trace
            // so that production issues can be diagnosed.
            logger.error("Unexpected error while validating document", e);

            // FIX: Do not return null after an unexpected exception.
            // Returning a validation result prevents callers from receiving
            // a null result.
            return createValidationFailure("Unexpected validation error");
        }
    }

    public void validateBatch(List<Document> docs) {
        for (Document doc : docs) {
            try {
                ValidationResult r = validate(doc);

                // FIX: Guard against a null ValidationResult so that a
                // validation failure cannot cause a NullPointerException.
                if (r != null && r.isValid()) {
                    saveResult(r);
                }

            } catch (Exception e) {
                // FIX: Do not silently swallow unexpected exceptions.
                // Log the exception using SLF4J so production failures
                // remain visible and diagnosable.
                logger.error(
                        "Unexpected error while validating document in batch",
                        e
                );
            }
        }
    }

}