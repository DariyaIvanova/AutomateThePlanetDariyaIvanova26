package models;
//домашното изисква да сравняваме Request ID и Title, затова новият модел съдържа точно тези две полета.

public record RequestCsvRow(String requestId, String title) {
}
