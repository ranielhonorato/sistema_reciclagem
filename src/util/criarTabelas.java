package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class criarTabelas {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String url = "jdbc:mysql://127.0.0.1:3306/teste?user=root";

        System.out.print("Usuario: ");
        String usuario = input.next();

        System.out.print("Senha: ");
        String senha = input.next();
            
        String sqlCargo = "CREATE TABLE IF NOT EXISTS Cargo ("
                + "idCargo INT AUTO_INCREMENT PRIMARY KEY, "
                + "nomeCargo VARCHAR(100) NOT NULL, "
                + "valorSalario DOUBLE NOT NULL, "
                + "descricao TEXT NOT NULL"
                + ")";

        String sqlEnderecoFuncionario = "CREATE TABLE IF NOT EXISTS EnderecoFuncionario ("
                    + "idEndereco INT AUTO_INCREMENT PRIMARY KEY, "
                    + "logradouro TEXT NOT NULL, "
                    + "numero TEXT NOT NULL, "
                    + "complemento TEXT, "
                    + "bairro TEXT NOT NULL, "
                    + "cidade TEXT NOT NULL, "
                    + "estado TEXT NOT NULL, "
                    + "cep TEXT NOT NULL"
                    + ")";

        String sqlHorarios = "CREATE TABLE IF NOT EXISTS Horarios ("
                    + "idHorarios INT PRIMARY KEY AUTO_INCREMENT, "
                    + "entrada VARCHAR(5), "
                    + "saidaAlmoco VARCHAR(5), "
                    + "voltaAlmoco VARCHAR(5), "
                    + "saida VARCHAR(5)"
                    + ")";

        String sqlFuncionario = "CREATE TABLE IF NOT EXISTS Funcionario ("
                    + "idFuncionario INT AUTO_INCREMENT PRIMARY KEY, "
                    + "nomeCompleto VARCHAR(100) NOT NULL, "
                    + "cpf VARCHAR(11) NOT NULL, "
                    + "matricula VARCHAR(10) NOT NULL UNIQUE, "
                    + "idEndereco INT NOT NULL, "
                    + "idCargo INT NOT NULL, "
                    + "CONSTRAINT fk_Funcionario_Cargo FOREIGN KEY (idCargo) REFERENCES Cargo(idCargo), "
                    + "CONSTRAINT fk_Funcionario_EnderecoFuncionario FOREIGN KEY (idEndereco) REFERENCES EnderecoFuncionario(idEndereco)"
                    + ")";

        String sqlTelefoneFuncionario = "CREATE TABLE IF NOT EXISTS TelefoneFuncionario ("
                    + "idTelefone INT AUTO_INCREMENT PRIMARY KEY, "
                    + "numeroTelefone VARCHAR(11) NOT NULL, "
                    + "matricula VARCHAR(10) NOT NULL, "
                    + "CONSTRAINT fkTelefoneFuncionario_Funcionario FOREIGN KEY (matricula) REFERENCES Funcionario(matricula)"
                    + ")";

        String sqlRegistrosDeHorarios = "CREATE TABLE IF NOT EXISTS RegistrosDeHorarios ("
                    + "idRegistroHorario INT AUTO_INCREMENT PRIMARY KEY, "
                    + "idFuncionario INT NOT NULL, "
                    + "idHorarios INT NOT NULL, "
                    + "data VARCHAR(10) NOT NULL, "
                    + "CONSTRAINT fk_RegistrosDeHorarios_Funcionario FOREIGN KEY (idFuncionario) REFERENCES Funcionario(idFuncionario), "
                    + "CONSTRAINT fk_RegistrosDeHorarios_Horarios FOREIGN KEY (idHorarios) REFERENCES Horarios(idHorarios)"
                    + ")";

        String sqlCliente = "CREATE TABLE IF NOT EXISTS tb_cliente ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + "nome VARCHAR(90), "
                + "email VARCHAR(100)"
                + ");";

        String sqlPessoaJuridica = "CREATE TABLE IF NOT EXISTS tb_pessoa_juridica ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + "cnpj VARCHAR(14) NOT NULL, "
                + "cliente_id INT NOT NULL, "
                + "CONSTRAINT fk_pj_cliente FOREIGN KEY (cliente_id) REFERENCES tb_cliente(id) ON DELETE CASCADE, "
                + "CONSTRAINT cpnj_unico UNIQUE (cnpj)"
                + ");";

        String sqlPessoaFisica = "CREATE TABLE IF NOT EXISTS tb_pessoa_fisica ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + "data_nascimento DATE NOT NULL, "
                + "cpf VARCHAR(11) NOT NULL, "
                + "cliente_id INT NOT NULL, "
                + "CONSTRAINT fk_pf_cliente FOREIGN KEY (cliente_id) REFERENCES tb_cliente(id) ON DELETE CASCADE, "
                + "CONSTRAINT cpf_unico UNIQUE (cpf)"
                + ");";

        String sqlTelefone = "CREATE TABLE IF NOT EXISTS tb_telefone ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + "telefone VARCHAR(11), "
                + "cliente_id INT NOT NULL, "
                + "CONSTRAINT telefone_unico UNIQUE (telefone), "
                + "CONSTRAINT fk_telefone_cliente FOREIGN KEY (cliente_id) REFERENCES tb_cliente(id) ON DELETE CASCADE"
                + ");";

        String sqlEndereco = "CREATE TABLE IF NOT EXISTS tb_endereco ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + "rua VARCHAR(90), "
                + "bairro VARCHAR(90), "
                + "cep VARCHAR(8), "
                + "cliente_id INT NOT NULL, "
                + "CONSTRAINT fk_endereco_cliente FOREIGN KEY (cliente_id) REFERENCES tb_cliente(id) ON DELETE CASCADE"
                + ");";

        String sqlUsuarios = "CREATE TABLE IF NOT EXISTS Usuarios ("
                + "idUsuario INT AUTO_INCREMENT PRIMARY KEY, "
                + "idFuncionario INT NOT NULL, "
                + "usuario VARCHAR(100) NOT NULL UNIQUE, "
                + "senha TEXT NOT NULL, "
                + "CONSTRAINT fk_Usuarios_Funcionario FOREIGN KEY (idFuncionario) REFERENCES Funcionario(idFuncionario)"
                + ")";
        String sqlOrdemServico = "CREATE TABLE IF NOT EXISTS tb_ordem_servico ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + "cliente_id INT NOT NULL, "
                + "tipo VARCHAR(30) NOT NULL, "
                + "status VARCHAR(30) NOT NULL, "
                + "data_abertura DATE NOT NULL, "
                + "data_conclusao DATE NULL, "
                + "CONSTRAINT fk_os_cliente FOREIGN KEY (cliente_id) REFERENCES tb_cliente(id)"
                + ");";

        String sqlMaterial = "CREATE TABLE IF NOT EXISTS tb_material ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + "tipo VARCHAR(60) NOT NULL, "
                + "peso_kg DECIMAL(10, 2) NOT NULL, "
                + "status VARCHAR(30) NOT NULL, "
                + "ordem_servico_entrada_id INT NULL, "
                + "ordem_servico_venda_id INT NULL, "
                + "CONSTRAINT fk_material_os_entrada FOREIGN KEY (ordem_servico_entrada_id) REFERENCES tb_ordem_servico(id), "
                + "CONSTRAINT fk_material_os_venda FOREIGN KEY (ordem_servico_venda_id) REFERENCES tb_ordem_servico(id)"
                + ");";

        String sqlSolicitacaoRetirada = "CREATE TABLE IF NOT EXISTS tb_solicitacao_retirada ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + "cliente_id INT NOT NULL, "
                + "endereco_retirada VARCHAR(255) NOT NULL, "
                + "data_retirada DATE NOT NULL, "
                + "data_abertura DATE NOT NULL, "
                + "status VARCHAR(30) NOT NULL, "
                + "CONSTRAINT fk_solicitacao_cliente FOREIGN KEY (cliente_id) REFERENCES tb_cliente(id)"
                + ");";

        String sqlSolicitacaoMaterial = "CREATE TABLE IF NOT EXISTS tb_solicitacao_retirada_material ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + "solicitacao_id INT NOT NULL, "
                + "tipo_material VARCHAR(60) NOT NULL, "
                + "quantidade_kg DECIMAL(10, 2) NOT NULL, "
                + "CONSTRAINT fk_solicitacao_mat FOREIGN KEY (solicitacao_id) REFERENCES tb_solicitacao_retirada(id) ON DELETE CASCADE"
                + ");";
        
        String sql1 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Diretor(a) Executivo(a) (CEO)', 45000.00, " +
            "'Define a visão estratégica global, lidera o conselho executivo e responde pelos resultados gerais e expansão da empresa.')";

        String sql2 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Diretor(a) de Operações (COO)', 35000.00, " +
            "'Supervisiona todas as operações industriais e logísticas, garantindo eficiência produtiva e alinhamento entre as unidades.')";

        String sql3 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Diretor(a) Financeiro(a) (CFO)', 36000.00, " +
            "'Gerencia a saúde financeira, investimentos, orçamento anual, planejamento tributário e captação de recursos.')";

        String sql4 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Diretor(a) de Economia Circular e Sustentabilidade', 25000.00, " +
            "'Estrutura novos negócios sustentáveis, parcerias de logística reversa corporativa e metas institucionais de ESG.')";

        String sql5 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Gerente de RH', 16000.00, " +
            "'Define políticas de gestão de pessoas, planos de carreira, cultura organizacional e orçamento de pessoal.')";

        String sql6 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Coordenador(a) de RH', 8500.00, " +
            "'Supervisiona as rotinas de recrutamento, treinamento, avaliação de desempenho e clima organizacional.')";

        String sql7 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Analista de Recrutamento e Seleção', 4200.00, " +
            "'Conduz processos seletivos, triagem de currículos, entrevistas e integração de novos colaboradores.')";

        String sql8 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Analista de Departamento Pessoal', 4000.00, " +
            "'Gerencia folha de pagamento, ponto eletrônico, benefícios, admissões, rescisões e obrigações trabalhistas (eSocial).')";

        String sql9 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Assistente de RH', 2300.00, " +
            "'Oferece suporte operacional em documentações, agendamentos de exames médicos, arquivos e atendimento interno aos funcionários.')";

        String sql10 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Gerente de Operações Ambientais', 15000.00, " +
            "'Administra a unidade industrial, controlando metas de volume processado, custos operacionais e produtividade da fábrica.')";

        String sql11 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Supervisor(a) de Planta', 6500.00, " +
            "'Coordena os turnos de trabalho no galpão, distribui equipes nas linhas e acompanha indicadores diários de produção.')";

        String sql12 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Líder de Linha de Triagem', 2800.00, " +
            "'Orienta diretamente os auxiliares na esteira, controla o ritmo de separação e garante a pureza dos materiais triados.')";

        String sql13 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Operador(a) de Prensa e Triturador', 2100.00, " +
            "'Opera máquinas de compactação (enfardadeiras) e trituração para reduzir volume e preparar fardos para venda.')";

        String sql14 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Auxiliar de Triagem', 1650.00, " +
            "'Realiza a separação manual de resíduos (plásticos, metais, papelão, vidro) nas esteiras, removendo rejeitos e contaminantes.')";

        String sql15 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Gerente de Logística', 15300.00, " +
            "'Planeja a cadeia de suprimentos, otimiza custos de transporte e gerencia o fluxo de entrada e saída de materiais.')";

        String sql16 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Coordenador(a) de Logística Reversa', 8000.00, " +
            "'Roteiriza coletas em clientes e pontos de entrega voluntária, dimensionando veículos e prazos de atendimento.')";

        String sql17 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Supervisor(a) de Frota', 5500.00, " +
            "'Controla manutenção preventiva de caminhões, consumo de combustível, documentação veicular e escalas de motoristas.')";

        String sql18 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Chefe de Pátio', 4200.00, " +
            "'Organiza o tráfego interno de caminhões, o armazenamento de fardos no estoque e o carregamento/descarregamento no galpão.')";

        String sql19 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Motorista de Coleta', 3000.00, " +
            "'Conduz caminhões para recolher resíduos em geradores industriais, comerciais ou urbanos até a planta de triagem.')";

        String sql20 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Operador(a) de Empilhadeira / Pá Carregadeira', 2400.00, " +
            "'Movimenta fardos prensados, big bags, paletes e materiais a granel dentro do pátio e estoque.')";

        String sql21 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Operador(a) de Balança', 2100.00, " +
            "'Realiza a pesagem de entrada e saída dos caminhões na balança rodoviária, emitindo tickets de carga.')";

        String sql22 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Ajudante de Carga e Descarga', 1700.00, " +
            "'Auxilia na movimentação manual de materiais, amarração de cargas e limpeza das áreas de embarque.')";

        String sql23 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Gerente Comercial (Key Account)', 15000.00, " +
            "'Gerencia grandes contas geradoras de resíduos e negocia contratos de prestação de serviços ambientais de longo prazo.')";

        String sql24 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Executivo(a) de Vendas', 6000.00, " +
            "'Comercializa matéria-prima reciclada (fardos, granulados, sucata) para indústrias transformadoras.')";

        String sql25 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Comprador(a) de Resíduos/Sucata', 4500.00, " +
            "'Negocia e adquire matéria-prima reciclável de cooperativas, sucateiros e indústrias para abastecer a planta.')";

        String sql26 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Analista Comercial', 3800.00, " +
            "'Elabora propostas comerciais, tabelas de preços (baseadas na cotação de commodities recicláveis) e relatórios de vendas.')";

        String sql27 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Assistente Comercial', 2200.00, " +
            "'Dá suporte no cadastro de clientes, emissão de pedidos de venda/compra e acompanhamento de entregas.')";

        String sql28 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Gerente de EHS', 14500.00, " +
            "'Garante a conformidade legal ambiental e de segurança do trabalho, liderando auditorias e certificações (ISO 14001, ISO 45001).')";

        String sql29 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Engenheiro(a) de Segurança do Trabalho', 10500.00, " +
            "'Elabora programas de prevenção de riscos (PGR), inspeciona máquinas (NR-12) e define padrões de EPIs.')";

        String sql30 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Analista de Gestão de Resíduos', 4500.00, " +
            "'Controla a rastreabilidade dos materiais desde a coleta até a destinação final, elaborando inventários ambientais.')";

        String sql31 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Analista de Controle de Qualidade', 4200.00, " +
            "'Inspeciona cargas recebidas e fardos prontos para medir índices de umidade, impurezas e contaminação.')";

        String sql32 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Técnico(a) em Segurança do Trabalho', 3400.00, " +
            "'Fiscaliza o uso de EPIs no chão de fábrica, ministra treinamentos de segurança e investiga incidentes.')";

        String sql33 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Técnico(a) em Meio Ambiente', 3200.00, " +
            "'Emite e confere documentos obrigatórios como MTR (Manifesto de Transporte de Resíduos) e CDF (Certificado de Destinação Final).')";

        String sql34 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Engenheiro(a) de Manutenção', 11000.00, " +
            "'Analisa falhas recorrentes em equipamentos, projeta melhorias mecânicas e gerencia peças de reposição críticas.')";

        String sql35 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Coordenador(a) de Manutenção', 9000.00, " +
            "'Planeja cronogramas de manutenção preventiva e corretiva para evitar paradas não programadas nas esteiras e prensas.')";

        String sql36 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Eletricista Industrial', 3400.00, " +
            "'Realiza manutenção em painéis elétricos, motores, sensores das esteiras e automação industrial da planta.')";

        String sql37 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Mecânico(a) Industrial', 3200.00, " +
            "'Executa reparos mecânicos, trocas de rolamentos, correias transportadoras e sistemas hidráulicos das prensas.')";

        String sql38 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Auxiliar de Manutenção', 1900.00, " +
            "'Apoia mecânicos e eletricistas na lubrificação de máquinas, limpeza técnica e organização de ferramentas.')";

        String sql39 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Gerente Financeiro/Administrativo', 15000.00, " +
            "'Controla fluxo de caixa, fechamento contábil, conciliações bancárias e contratos administrativos da unidade.')";

        String sql40 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Coordenador(a) Jurídico/Regulatório', 9500.00, " +
            "'Acompanha licenças ambientais (IBAMA, órgãos estaduais), contratos comerciais e questões trabalhistas/regulatórias.')";

        String sql41 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Analista Contábil/Fiscal', 4500.00, " +
            "'Apura impostos (incluindo créditos tributários específicos da cadeia de reciclagem), emite notas fiscais e concilia balanços.')";

        String sql42 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Analista Financeiro', 4200.00, " +
            "'Executa contas a pagar (fornecedores de sucata, frete), contas a receber (indústrias compradoras) e faturamento.')";

        String sql43 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Assistente Administrativo', 2100.00, " +
            "'Realiza rotinas de escritório, controle de suprimentos internos, arquivo documental e recepção.')";

        String sql44 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Gerente de TI', 17000.00, " +
            "'Define a arquitetura tecnológica, segurança da informação, infraestrutura de rede e governança dos sistemas da empresa.')";

        String sql45 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Coordenador(a) de Sistemas e Dados', 10500.00, " +
            "'Lidera projetos de software (ERP, sistemas de triagem e balança) e estrutura indicadores de BI para a gestão.')";

        String sql46 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Analista de Sistemas / DBA', 6500.00, " +
            "'Desenvolve, mantém e integra bancos de dados, garantindo disponibilidade e integridade das informações operacionais.')";

        String sql47 =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Técnico(a) de Suporte de TI', 2600.00, " +
            "'Presta atendimento técnico aos usuários, mantém computadores, tablets das linhas de triagem e redes Wi-Fi do galpão.')";

        try (Connection conexao = DriverManager.getConnection(url, usuario, senha);
             Statement stmt = conexao.createStatement()) {

            stmt.execute(sqlCargo);
            System.out.println("Tabela 'Cargo' criada com sucesso!");

            stmt.execute(sqlEnderecoFuncionario);

            System.out.println("Tabela 'EnderecoFuncionario' criada com sucesso!");

            stmt.execute(sqlHorarios);
            System.out.println("Tabela 'Horarios' criada com sucesso!");

            stmt.execute(sqlFuncionario);
            System.out.println("Tabela 'Funcionario' criada com sucesso!");

            stmt.execute(sqlTelefoneFuncionario);
            System.out.println("Tabela 'TelefoneFuncionario' criada com sucesso!");

            stmt.execute(sqlRegistrosDeHorarios);
            System.out.println("Tabela 'RegistrosDeHorarios' criada com sucesso!");

            stmt.execute(sqlUsuarios);
            System.out.println("Tabela 'Usuarios' criada com sucesso!");

            stmt.execute(sqlCliente);
            System.out.println("Tabela 'tb_cliente' criada com sucesso!");
            
            stmt.execute(sqlPessoaJuridica);
            System.out.println("Tabela 'tb_pessoa_juridica' criada com sucesso!");

            stmt.execute(sqlPessoaFisica);
            System.out.println("Tabela 'tb_pessoa_fisica' criada com sucesso!");

            stmt.execute(sqlTelefone);
            System.out.println("Tabela 'tb_telefone' criada com sucesso!");

            stmt.execute(sqlEndereco);
            System.out.println("Tabela 'tb_endereco' criada com sucesso!");

            stmt.execute(sql1);
            stmt.execute(sql2);
            stmt.execute(sql3);
            stmt.execute(sql4);
            stmt.execute(sql5);
            stmt.execute(sql6);
            stmt.execute(sql7);
            stmt.execute(sql8);
            stmt.execute(sql9);
            stmt.execute(sql10);
            stmt.execute(sql11);
            stmt.execute(sql12);
            stmt.execute(sql13);
            stmt.execute(sql14);
            stmt.execute(sql15);
            stmt.execute(sql16);
            stmt.execute(sql17);
            stmt.execute(sql18);
            stmt.execute(sql19);
            stmt.execute(sql20);
            stmt.execute(sql21);
            stmt.execute(sql22);
            stmt.execute(sql23);
            stmt.execute(sql24);
            stmt.execute(sql25);
            stmt.execute(sql26);
            stmt.execute(sql27);
            stmt.execute(sql28);
            stmt.execute(sql29);
            stmt.execute(sql30);
            stmt.execute(sql31);
            stmt.execute(sql32);
            stmt.execute(sql33);
            stmt.execute(sql34);
            stmt.execute(sql35);
            stmt.execute(sql36);
            stmt.execute(sql37);
            stmt.execute(sql38);
            stmt.execute(sql39);
            stmt.execute(sql40);
            stmt.execute(sql41);
            stmt.execute(sql42);
            stmt.execute(sql43);
            stmt.execute(sql44);
            stmt.execute(sql45);
            stmt.execute(sql46);
            stmt.execute(sql47);
            System.out.println("Cargos cadastrados com sucesso!");

        } catch (SQLException e) {
            System.err.println("Erro ao criar tabela: " + e.getMessage());
            e.printStackTrace();
        } finally {
            input.close();
        }
    }
}
