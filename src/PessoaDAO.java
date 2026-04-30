import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.util.*;

public class PessoaDAO{
    public void cadastrar(Pessoa p) throws Exception{

        //claúsula catch or declare
        //1. Definir o comando SQL
        var sql = "INSERT INTO tb_pessoa(nome, fone, email) Values(?, ?, ?)";
        
        //2. Estabelecer uma conexão com o SGBD
        var conexao = ConnectionFactory.obterConexao();

        //3. Preparar o comando
        PreparedStatement ps = conexao.prepareStatement(sql);
        //4. Substituir eventuais placeholders
        ps.setString(1, p.getNome());
        ps.setString(2, p.getFone());
        ps.setString(3, p.getEmail());
        //5, Executar comando
        ps.execute();
        ps.close();
        conexao.close();
    }
    public List <Pessoa> listar() throws Exception{
        //1 Construir uma lista de pessoas
        List<Pessoa> pessoas = new ArrayList<>();
        //2 Definir o comando SQL
        var sql = "SELECT * FROM tb_pessoa";
        //3 Estabelecer uma ocnexão com o banco
        //4 Preparar o banco
        //try-with-resources
        try(
            var conexao = ConnectionFactory.obterConexao();
            var ps = conexao.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            //5
            //6
            
        ){
            //7
            rs.next();
            int codigo = rs.getInt("cod_pessoa");
            String nome = rs.getString("nome");
            String fone = rs.getString("fone");
            String email = rs.getString("email");
            var pessoa =
                Pessoa.builder()
                .codigo(codigo).nome(nome).fone(fone).email(email).build();
            pessoas.add(pessoa);
            
            
        }
    }    
}
