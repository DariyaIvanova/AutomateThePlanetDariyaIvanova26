
package models;
//специален тип клас, предназначен основно за съхранение на данни.
//удобен начин да представим данни с по-малко код.
//       Class	                                 Record
//Може да съдържа променяеми полета	 <=> Компонентите са private final
//Пишем конструктори и getter-и при нужда  <=>	Генерират се автоматично
//Може да наследява друг клас  <=>	Не може да наследява друг клас
//Подходящ за сложна логика и състояние	 <=> Подходящ за модели на данни

public record NewRequestData(
        String title,
        String category,
        Priority priority
) {

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {

        private String title = "Data-driven request " + System.currentTimeMillis();
        private String category = "public-safety";
        private Priority priority = Priority.HIGH;

        public Builder title(String title) {
            this.title = title;
            return this;
        }

        public Builder category(String category) {
            this.category = category;
            return this;
        }

        public Builder priority(Priority priority) {
            this.priority = priority;
            return this;
        }

        public NewRequestData build() {
            return new NewRequestData(title, category, priority);
        }
    }
}
