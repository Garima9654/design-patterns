package org.example.composite;

public class TestComposite {
    public static void main(String[] args){
        HtmlTag parentTag = new ParentHtmlTag("<html>");
        parentTag.setStartTag("<html");
        parentTag.setEndTag("</html");

        HtmlTag p1= new ParentHtmlTag("<body>");
        p1.setStartTag("<body>");
        p1.setEndTag("</body>");

        parentTag.addChildTag(p1);

        HtmlTag c1= new HtmlElement("<p>");
        c1.setStartTag("<p>");
        c1.setEndTag("</p>");
        c1.setTagBody("Test html tag library");

        p1.addChildTag(c1);

        HtmlTag c2= new HtmlElement("<p>");
        c2.setStartTag("<p>");
        c2.setEndTag("</p>");
        c2.setTagBody("paragraph 2");

        p1.addChildTag(c2);

        parentTag.generateHtml();
    }
}

/*
- Composite mei chize parent leaf ke form mei rakhi jaati hai
- jisme ek parent root hota h or bhi parent node hote hai jo child ki functionalities override krskte hai
- but child sirf generic methods hi leekh skta hai
- jaise yaha ek root htmlTag hai , ek parentHtmlTag hai jisme childrens tag bhi hai array ki form mei,
or ek HtmlElemen hai jo child hai
**/
