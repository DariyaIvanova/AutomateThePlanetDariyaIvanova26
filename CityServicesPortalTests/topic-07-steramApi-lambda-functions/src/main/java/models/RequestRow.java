
package models;

public record RequestRow(String title, String priority) {

    //Това е Java Record. Той представлява обект, който съхранява две стойности:
    //- title - заглавието на заявката.
    //- priority - приоритетът на заявката.
    //Java автоматично генерира методите title() и priority(), чрез които получаваме съхранените стойности:
    //request.title();     // "Broken streetlight"
    //request.priority();  // "High"
    //Това е обикновен Java обект, в който съхраняваме информацията, прочетена от таблицата.
}
