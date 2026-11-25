--sistema de cadastro de horario de clientes para barbearias

somente os barbeiros do local podem acessar
cada um acessa somente sua conta
barbeiros podem desmarcar e cadastrar clientes e data e hora de atendimento
se barbeiro x tentar cancelar um agendamento do barbeiro y ele recebe o http 403
em caso de tentar acessar a conta, o barbeiro deve acessar por qualquer dado pessoal que cadastrou + senha. recebendo um codigo por email ou sms pra confirmar o acesso
é obrigatorio cadastrar email ou numero de telefone pra criar a sua conta
o sistema identifica se o cliente ja esta cadastrado por nome, sobrenome e numero de telefone
o numero de telefone é unico num estabelecimento, e não pode ser duplicado
caso tente cadastrar numero de telefone existente naquela barbearia local, não sera permitido 
o cliente nao pode estar agendado com mais de um barbeiro ao mesmo tempo na mesma barbearia
um barbeiro não pode ter mais de um cliente na mesma data e horário
assim como não pode ter clientes em estabelecimentos diferentes no mesmo horário
barbeiros podem alterar datas e horarios dos seus respectivos clientes que estiverem agendados
um admin ou moderador convida por meio de link um barbeiro pra se cadastrar
dados sensiveis de cada barbeiro, admin ou mod não podem e não devem ser vistos por ninguem alem do proprio dono da conta da conta em questão (senha, email e numero de telefone)
cada agendamento deve ser encerrado apos concluido, caso não seja encerrado em até duas horas após inicio do horario de atendimento (estabelecido pelo proprio barbeiro) o programa encerra por conta propria o atendimento
podem se colocar até três moderadores + admin por barbearia, sendo possivel um admin promover um barbeiro pra qualquer outro do(s) estabelecimento(s) que pertence (qualquer outro que esteja registrado no estabelecimento)
o admin será o que registrar o estabelecimento em questão primeiro
o estabelecimento contera endereço, nome do estabelecimento, país, cidade, CEP, CNPJ e horario de funcionamento
o horario de funcionamento deve receber horario e dia da semana de segunda a domingo. deve se por o horario por dia da semana
os agendamentos não podem ser agendados fora do horario de agendamento, caso tente recebera a resposta HTTP 422 com a mensagem "fora do horario de funcionamento"
somente o admin pode alterar dados do estabelecimento
o(s) moderador(es) e admin podem convidar e remover barbeiros de estabelecimentos em que são moderadores
o admin pode promover um mod do seu estabelcimento a admin, e pra remove los será necessario que o barbeiro cadastrado passe o codigo que recebera em SMS ou por email para o admin inserir e confirmar a sua retirada do programa. este codigo tem validade de 48 horas no horario local de onde a barbearia esta cadastrada
caso o código pra remoção não seja informado, somente o admin poderá remover sem necessidade de codigo. mas o admin só pode remover sem código depois dessa tentativa ser feita
ao passar o cargo de admin a outra barbeiro no estabelecimento, o admin que o passou perde seus privilegios de admin e se torna moderador apenas
moderadores não podem remover outros moderadores, e não podem tambem remover admins
para passar o cargo de admin, o admin que quer passar seu cargo deve confirmar o codigo codigo recebido em seu email ou telefone por SMS ai sim seu cargo sera transferido
toda vez que um codigo precisar ser solicitado, a pessoa que o solicitou escolhe se chegará por email ou telefone
o convite nada mais será que um link web que o mod ou admin envia para cadastro de um barbeiro ao seu estabelecimento
o link tem validade de 24 horas, caso expire, o processo de enviar o link deve ser repetido
o link ja sera para cadastro no estabelecimento em especifico que o admin ou mod escolheu, não sendo necessario o novo barbeiro escolher o estabelecimento