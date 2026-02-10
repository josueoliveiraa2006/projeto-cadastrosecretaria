const lista = document.getElementById('aluno-lista');

async function listarAlunos() {
  try {
    // Chama a API Spring Boot
    const res = await fetch('http://localhost:8080/alunos');
    const alunos = await res.json(); // JSON do backend
    lista.innerHTML = ''; // Limpa a lista

    alunos.forEach(a => {
      const li = document.createElement('li');
      // Usando innerHTML para que o <br> funcione
      li.innerHTML = `
        ID: ${a.id}<br>
        Nome: ${a.nome}<br>
        Idade: ${a.idade} anos<br>
        Curso: ${a.curso ?? '(não informado)'}<br>
        Email: ${a.email ?? '(não informado)'}
      `;
      lista.appendChild(li);
    });
  } catch (error) {
    console.error("Erro ao listar alunos:", error);
    lista.innerHTML = "<li>Erro ao carregar alunos.</li>";
  }
}

// Chama a função para carregar os alunos na página
listarAlunos();

// ---------------------------
// Formulário de cadastro
// ---------------------------
const form = document.getElementById('form-aluno');
const mensagem = document.getElementById('mensagem');

form.addEventListener('submit', async (e) => {
  e.preventDefault(); // evita recarregar a página

  const aluno = {
    nome: document.getElementById('nome').value,
    idade: parseInt(document.getElementById('idade').value),
    curso: document.getElementById('curso').value,
    email: document.getElementById('email').value
  };

  try {
    const res = await fetch('http://localhost:8080/alunos', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(aluno)
    });

    if(res.ok){
      mensagem.textContent = "Aluno cadastrado com sucesso!";
      mensagem.style.color = "green";
      form.reset();
      listarAlunos(); // Atualiza a lista automaticamente
    } else {
      mensagem.textContent = "Erro ao cadastrar aluno!";
      mensagem.style.color = "red";
    }

  } catch (error) {
    mensagem.textContent = "Erro na comunicação com a API!";
    mensagem.style.color = "red";
    console.error(error);
  }
});
