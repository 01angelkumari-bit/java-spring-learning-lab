package Spring_config_without_xml;


import org.springframework.stereotype.Component;
import org.w3c.dom.ls.LSOutput;

@Component("first student")
public class student {

    public void study(){
        System.out.println("student is reading book");
    }

}
