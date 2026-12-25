import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        var respuesta=new org.springframework.mock.web.MockHttpServletResponse();
        respuesta.setStatus(Integer.parseInt(args[0]));
        try {
            var resultado=org.mockito.Mockito.mock(org.springframework.test.web.servlet.MvcResult.class);
            org.mockito.Mockito.when(resultado.getResponse()).thenReturn(respuesta);
            org.springframework.test.web.servlet.result.MockMvcResultMatchers.status().isCreated().match(resultado);
            System.out.println("pasa");
        } catch(AssertionError e){ System.out.println("falla"); }
    }
}
