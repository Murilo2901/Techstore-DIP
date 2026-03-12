import org.example.ServicoEmail;
import org.example.ServicoSMS;
import org.example.interfaces.Comunicador;

public class Main {
    public static void main(String[] args) {


        Comunicador email = new ServicoEmail();
        RecuperadorDeSenha recuperadorEmail = new RecuperadorDeSenha(email);
        recuperadorEmail.recuperar("usuario@tech.com");

        System.out.println("---");


        Comunicador sms = new ServicoSMS();
        RecuperadorDeSenha recuperadorSMS = new RecuperadorDeSenha(sms);
        recuperadorSMS.recuperar("99999-9999");
    }

    public static class RecuperadorDeSenha {
        private final Comunicador comunicador;

        public RecuperadorDeSenha(Comunicador comunicador) {
            this.comunicador = comunicador;
        }

        public void recuperar(String email) {
            String link = "http://techstore.com/reset?token=123";
            comunicador.enviar("Clique no link para resetar sua senha: " + link);
        }
    }
}
