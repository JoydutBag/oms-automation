# AI Testing Approach

## 1. How I Would Test Non-Deterministic AI Outputs

Unlike traditional applications, AI systems may generate different responses for the same input. Therefore, I would not depend only on exact text matching.

My approach would include:

- **Schema validation:** Verify that AI responses follow the expected JSON structure and mandatory fields.
- **Semantic validation:** Check whether the generated response is relevant to the input and business requirement.
- **Golden datasets:** Maintain a set of representative inputs and expected output characteristics for regression testing.
- **Repeated execution:** Run the same input multiple times to identify unexpected variations.
- **Threshold-based evaluation:** Use quality metrics and acceptance thresholds rather than exact string comparisons.
- **Human evaluation:** Review important or ambiguous outputs where automated validation is insufficient.
- **Safety validation:** Verify that the AI does not expose sensitive information or generate harmful or unsupported responses.

## 2. Example

Consider an AI feature that generates test cases from a Jira requirement.

Input:
"Verify that a user cannot create an order with quantity zero."

Expected output characteristics:

- A test case should be generated.
- Quantity zero should be covered.
- The expected result should indicate that the order is rejected.
- The generated test case should contain valid preconditions and steps.
- The output should follow the required format.

I would validate these conditions instead of comparing the generated test case with an exact sentence.

## 3. Challenges Compared with Traditional Testing

| Traditional Testing | AI Testing |
|---|---|
| Usually deterministic output | Output may vary |
| Exact assertions are common | Semantic assertions are important |
| Expected result is predefined | Expected behaviour may need quality thresholds |
| Failures are generally reproducible | Failures may depend on prompts and model behaviour |
| Functional correctness is central | Correctness, relevance, consistency and safety matter |

## 4. Additional Validation

I would also test:

- Missing or incomplete input.
- Ambiguous prompts.
- Very long input.
- Invalid or unsupported requests.
- Hallucinated information.
- Sensitive data exposure.
- Response consistency across repeated runs.
- Model latency and timeout handling.

## 5. Conclusion

My approach would combine traditional functional testing with AI-specific evaluation techniques. I would use deterministic checks wherever possible, semantic evaluation for generated content, and human review for high-impact scenarios.