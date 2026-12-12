package com.gabriel.prototype;

import com.gabriel.prototype.models.Usuario;

public class Main {
    public static Usuario usuarioLogado;
    public static void main(String[] args) {
//        1. src/main/java/com/gabriel/prototype/repositories/RepositorySupport.java
//
//  • Genéricos <T, ID> e remoção do atributo/parâmetro colunas (que só servia ao antigo findBy parametrizado).
//  • Template Method para trabalhar com models: adicionados protected abstract LinkedHashMap<String, Object> objectMapper(T model) e protected abstract ID extractId(T model).
//  • save(Connection conn, T model): agora recebe o model diretamente, monta o INSERT ... RETURNING * com base no objectMapper(model) e corrige o bug do ResultSet usando try (ResultSet rs = ps.executeQuery()) com if (rs.
//                next()) antes de chamar rowMapper(rs).
//  • update(Connection conn, T model): obtém o ID via extractId(model) para o WHERE primaryKey = ? e as colunas via objectMapper(model) para o SET (sem incluir o ID no mapa).
//  • deleteById(Connection conn, ID id): exclusão restrita ao identificador (ID).
//  • findById(Connection conn, ID id) mantido como abstract (obrigatório nas subclasses) e listAll(Connection conn) com implementação padrão retornando List.of() para você sobrescrever quando precisar.
//  • Os métodos save, update, deleteById, findById e listAll ficaram public, permitindo que as subclasses os herdem diretamente para cumprir suas interfaces sem código repetido.
//
//        2. src/main/java/com/gabriel/prototype/repositories/interfaces/IUsuarioRepository.java
//
//  • Substituídos updateSenha, updateNome e updateUsername por int update(Connection conn, Usuario usuario) throws DataAccessException.
//  • Removido deleteByUsername, mantendo deleteById(Connection conn, Long id).
//  • Mantidos save, findById e findByUsername.
//
//        3. src/main/java/com/gabriel/prototype/repositories/UsuarioRepository.java
//
//  • Passou a estender RepositorySupport<Usuario, Long>.
//  • Implementou objectMapper(Usuario) (mapeando apenas nome, username e senha, sem id) e extractId(Usuario) (retornando usuario.getId()).
//  • Removidas as delegações manuais de save, update e deleteById (agora herdadas diretamente de RepositorySupport) e removido deleteByUsername e updateSenha.
//  • findById e findByUsername implementados localmente via o helper privado findByColuna.
//  ──────
//        Validação e por que não fiz o push
//
//  • Compilação: a compilação direta com javac de src/main/java/com/gabriel/prototype/repositories/RepositorySupport.java, src/main/java/com/gabriel/prototype/repositories/interfaces/IUsuarioRepository.java e
//        src/main/java/com/gabriel/prototype/repositories/UsuarioRepository.java (junto com suas dependências de model/exceção) passou sem erros. O ./mvnw compile não rodou aqui por bloqueio de arquivo de lock no ~/.m2 dentro do
//            ambiente isolado.
//  • Git / Push: não fiz commit nem push porque:
//        1. Já existem alterações suas em stage (UsuarioUpdateRequestDTO.java, UsuarioDadosPessoaisResponseDTO.java e UsuarioNaoEncontradoException.java) além de arquivos em andamento fora do escopo desta tarefa — como
//        src/main/java/com/gabriel/prototype/services/UsuarioService.java:53 (usuarioRepository.update(conn, id, );, que precisa ser ajustado para usuarioRepository.update(conn, usuario);) e os demais repositórios
//        (CategoriaRepository, CofrinhoRepository, etc.) que ainda estendem a assinatura antiga do RepositorySupport.
//        2. O diretório .git fica na pasta pai de backend e o push para origin exige acesso de rede externo.
    }
}