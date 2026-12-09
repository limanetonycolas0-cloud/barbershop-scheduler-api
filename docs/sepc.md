Spec: Sistema de agendamento para barbearias

Versão 1.0 (rascunho). Itens marcados com [ASSUMIDO] foram decididos por sugestão e devem ser confirmados ou trocados.

1. Objetivo

Sistema (API REST) para barbearias gerenciarem o agendamento de clientes. Apenas barbeiros vinculados a uma barbearia têm acesso. Cada barbeiro gerencia somente os próprios agendamentos, e cada barbearia é administrada por um admin e até 3 moderadores.

2. Atores e papéis
Papel	Descrição
Barbeiro	Conta global no sistema. Pode estar vinculado a várias barbearias ao mesmo tempo.
Moderador	Barbeiro com papel de gestão em uma barbearia (até 3 por barbearia).
Admin	Um por barbearia. É quem registra a barbearia.
O papel vive no vínculo barbeiro-barbearia, não no barbeiro. A mesma pessoa pode ser admin em uma barbearia e barbeiro comum em outra.
Clientes não têm login: são cadastrados pelos barbeiros.
Não autenticado: 401. Autenticado sem permissão: 403.
3. Tabela de permissões
Ação	Barbeiro	Moderador	Admin
Gerenciar os próprios agendamentos	✔	✔	✔
Gerenciar agendamentos de outro barbeiro	✘	✘	✘
Cadastrar e consultar clientes da barbearia	✔	✔	✔
Convidar barbeiro	✘	✔	✔
Remover barbeiro comum (com código)	✘	✔	✔
Remover barbeiro comum (sem código, após expirar)	✘	✘	✔
Remover moderador	✘	✘	✔
Remover admin	✘	✘	✘ (transfere o cargo antes)
Promover barbeiro a moderador	✘	✘	✔
Rebaixar moderador a barbeiro [ASSUMIDO]	✘	✘	✔
Transferir cargo de admin (a um moderador, com código)	✘	✘	✔
Alterar dados e horário de funcionamento da barbearia	✘	✘	✔
4. Requisitos funcionais
A. Barbearia

RF-A1: Registrar barbearia

Dado um barbeiro autenticado ou um novo cadastro, quando ele registra uma barbearia com nome, endereço, cidade, CEP, país, CNPJ e fuso horário, então a barbearia é criada e ele vira o admin dela.
Dado um CNPJ já cadastrado ou inválido (dígitos verificadores), quando tenta registrar, então recebe 409 (duplicado) ou 422 (inválido).

RF-A2: Alterar dados da barbearia

Dado o admin, quando altera os dados da barbearia, então a alteração é salva.
Dado um moderador ou barbeiro, quando tenta alterar, então recebe 403.

RF-A3: Horário de funcionamento

A barbearia define um intervalo (abertura e fechamento) por dia da semana, de segunda a domingo.
Dia sem intervalo cadastrado = fechado. [ASSUMIDO]
Dado que o admin muda o horário, então agendamentos já existentes são mantidos e a nova regra vale só para os novos. [ASSUMIDO]
B. Barbeiros, convites e papéis

RF-B1: Convidar barbeiro

Dado um admin ou moderador da barbearia X, quando gera um convite, então o sistema cria um link com token aleatório, de uso único, válido por 24h e já amarrado à barbearia X.
Dado um link expirado ou já usado, quando alguém o acessa, então recebe erro e o convite precisa ser gerado de novo.

RF-B2: Cadastro via convite (barbeiro novo)

Dado um convite válido, quando o convidado se cadastra com nome, senha e pelo menos um entre e-mail e telefone, então a conta é criada e vinculada à barbearia do convite como barbeiro comum.
E-mail e telefone do barbeiro são únicos no sistema inteiro. Duplicado: 409.

RF-B3: Convite para quem já tem conta

Dado um convite válido e um convidado que já tem conta, quando ele faz login e aceita, então só ganha o vínculo com a barbearia, sem criar nova conta. [ASSUMIDO]

RF-B4: Login

O barbeiro entra com e-mail ou telefone cadastrado + senha.
Em seguida recebe um código (e-mail ou SMS, à escolha, entre os canais que cadastrou) e só então recebe o token de acesso. (Prioridade 2, ver seção 8.)
Credenciais inválidas: 401.

RF-B5: Promover a moderador

Dado o admin e uma barbearia com menos de 3 moderadores, quando promove um barbeiro comum, então ele vira moderador.
Dado uma barbearia com 3 moderadores, quando tenta promover, então recebe 409 ("limite de moderadores atingido").

RF-B6: Rebaixar moderador [ASSUMIDO]

Dado o admin, quando rebaixa um moderador, então ele vira barbeiro comum e continua vinculado.

RF-B7: Transferir cargo de admin

Dado o admin e um moderador da mesma barbearia como alvo, quando o admin confirma o código recebido (e-mail ou SMS), então o alvo vira admin e o antigo admin vira moderador, na mesma transação.
Dado um alvo que não é moderador, quando tenta transferir, então recebe 422. [ASSUMIDO] (para entregar o cargo a um barbeiro comum, primeiro se promove a moderador)
Invariante: toda barbearia tem exatamente 1 admin e no máximo 3 moderadores, sempre.

RF-B8: Remover barbeiro (com código)

Dado um admin ou moderador, quando solicita a remoção de um barbeiro comum, então o barbeiro recebe um código (e-mail ou SMS, à escolha de quem solicitou, entre os canais cadastrados dele), válido por 48h.
Dado que o código é informado corretamente, então o vínculo com aquela barbearia é encerrado (a conta do barbeiro não é apagada).
Moderador não remove moderador nem admin: 403.

RF-B9: Remover barbeiro (sem código, só admin)

Dado que o pedido de remoção existe e o código expirou sem ser informado, quando o admin remove, então o vínculo é encerrado sem código. [ASSUMIDO]
Dado que não houve tentativa prévia, quando o admin tenta remover sem código, então recebe 409.
Dado um barbeiro com agendamentos futuros (AGENDADO) naquela barbearia, quando a remoção é feita, então recebe 409, até que os agendamentos sejam cancelados ou concluídos. [ASSUMIDO]

RF-B10: Privacidade dos barbeiros

Senha, e-mail e telefone nunca aparecem em respostas da API a terceiros, nem ao próprio dono no caso da senha.
Visível aos demais da barbearia: nome e papel.
C. Clientes

RF-C1: Cadastrar cliente

Dado um barbeiro vinculado à barbearia X, quando cadastra nome, sobrenome e telefone, então o cliente é criado dentro da barbearia X.

RF-C2: Cliente duplicado

O telefone do cliente é único por barbearia. A mesma pessoa pode ser cliente de duas barbearias.
Dado um telefone já cadastrado na barbearia, quando tenta cadastrar de novo, então recebe 409 e o sistema aponta o cliente existente (identificado por nome, sobrenome e telefone).

RF-C3: Consultar clientes

Clientes (nome, sobrenome, telefone) são visíveis apenas a barbeiros da mesma barbearia. [ASSUMIDO]
D. Agendamentos

RF-D1: Criar agendamento

Dado um barbeiro vinculado à barbearia X, quando agenda um cliente da barbearia X dentro do horário de funcionamento, em horário livre dele e do cliente, então é criado com status AGENDADO.
Campos: cliente, barbeiro, barbearia, início, duração (máximo 2h) [ASSUMIDO], observações.

RF-D2: Fora do horário de funcionamento

Dado que a barbearia está fechada no intervalo pedido (início ou fim = início + duração fora do horário, ou dia fechado), quando o barbeiro agenda, então recebe 422 "fora do horario de funcionamento".

RF-D3: Conflito do barbeiro

Um barbeiro não pode ter dois agendamentos com intervalos sobrepostos, inclusive entre barbearias diferentes.
Dado um conflito, quando tenta agendar, então recebe 409 "horário indisponível", sem revelar onde ou com quem é o outro agendamento.

RF-D4: Conflito do cliente

Um cliente não pode ter agendamentos sobrepostos com barbeiros diferentes na mesma barbearia. Erro: 409.

RF-D5: Reagendar

Dado o dono do agendamento AGENDADO, quando altera data e hora, então valem as mesmas regras de D2, D3 e D4.

RF-D6: Cancelar ("desmarcar")

Dado o dono do agendamento, quando cancela, então o status vira CANCELADO e o registro permanece no histórico. [ASSUMIDO]

RF-D7: Isolamento entre barbeiros

Dado um agendamento do barbeiro X, quando o barbeiro Y (inclusive moderador ou admin) tenta consultar, alterar ou cancelar, então recebe 403.
Agendamentos são visíveis somente ao dono. [ASSUMIDO]

RF-D8: Concluir

Dado o dono de um agendamento AGENDADO, quando o encerra após o atendimento, então o status vira CONCLUIDO.

RF-D9: Encerramento automático

Dado um agendamento AGENDADO não encerrado até 2h após o horário de início, então o sistema o encerra com status ENCERRADO_AUTOMATICAMENTE. [ASSUMIDO] (status próprio, para não misturar com um atendimento realmente concluído)
5. Códigos de verificação

Todos seguem o mesmo modelo: uso único, enviados ao canal escolhido por quem solicita (entre os cadastrados pelo destinatário).

Finalidade	Validade	Destinatário
Login (prioridade 2)	5 min [ASSUMIDO]	O próprio barbeiro
Transferência de cargo	10 min [ASSUMIDO]	O admin
Remoção de barbeiro	48h	O barbeiro a ser removido
Máximo de 5 tentativas por código, depois ele é invalidado. [ASSUMIDO]
Validades são durações. Instantes são guardados em UTC.
6. Regras de negócio
Status de agendamento: AGENDADO, CANCELADO, CONCLUIDO, ENCERRADO_AUTOMATICAMENTE.
Dois intervalos se sobrepõem se inicioA < fimB e inicioB < fimA.
Todas as datas e horas são guardadas em UTC e convertidas para o fuso horário da barbearia na apresentação e na validação do horário de funcionamento.
Códigos HTTP: 400 (requisição malformada), 401 (sem login), 403 (sem permissão), 404 (não encontrado), 409 (conflito: duplicado, horário ocupado, limite), 422 (viola regra de negócio).
Toda requisição que age em uma barbearia identifica qual (o barbeiro pode estar em várias).
7. Requisitos não funcionais (segurança e LGPD)
Senhas armazenadas apenas como hash (BCrypt ou Argon2).
Comunicação via HTTPS.
Respostas da API usam DTOs que não carregam senha, e-mail ou telefone de barbeiros.
Dados pessoais (e-mail, telefone, códigos) não aparecem em logs nem em mensagens de erro.
Tokens de convite aleatórios e imprevisíveis (nunca ids sequenciais).
Admins e moderadores usam apenas a API. O acesso direto ao banco é restrito à operação do sistema, com credenciais fora do código.
Retenção e exclusão de dados (direito do titular na LGPD): a definir antes de usar dados reais.
8. Fora do escopo da v1
Envio real de SMS e e-mail (será simulado com log, sem dados pessoais).
CPF.
Recuperação de senha. [ASSUMIDO]
Pagamento, notificações, feriados e folgas.
Barbearias fora do Brasil (campo país fixo).
Disponibilidade individual do barbeiro (agenda de trabalho própria).
Login de clientes.
2FA no login (RF-B4, segunda parte): requisito mantido, mas implementado depois do login simples. [ASSUMIDO]
9. Ordem sugerida de implementação
Entidades e banco: Barbearia, HorarioFuncionamento, Barbeiro, Vinculo (com papel), Cliente, Agendamento.
CRUD de barbearia, cliente e agendamento (blocos A, C, D).
Validação e tratamento de erros (422, 409).
Login simples com JWT e autorização por dono (RF-D7).
Papéis, convites e remoção (bloco B).
Encerramento automático (@Scheduled) e códigos de verificação.
2FA no login.
Testes derivados dos critérios acima.