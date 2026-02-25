package model;

public class Aluno extends Pessoa {
// atributos
	private String matricula;
	
	private double peso;
	private double altura;
	private String objetivo;

	
	//parametros (construtor)
	public Aluno(String matricula, String nome, int idade, double peso, double altura, String objetivo, char sexo) {
	    super(nome, idade, sexo); // chama construtor da classe Pessoa
	    this.matricula = matricula;
	    this.peso = peso;
	    this.altura = altura;
	    this.objetivo = objetivo;
	}
	  @Override
	    public String apresentar() {
	        return "Aluno: " + nome + " - Matrícula: " + matricula;
	    }

	
	//meteodos acessores e modificadores

	public String getMatricula() {
		return matricula;
	}

	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}

	public double getPeso() {
		return peso;
	}

	public void setPeso(double peso) {
		this.peso = peso;
	}

	public double getAltura() {
		return altura;
	}

	public void setAltura(double altura) {
		this.altura = altura;
	}

	public String getObjetivo() {
		return objetivo;
	}

	public void setObjetivo(String objetivo) {
		this.objetivo = objetivo;
	}

	public char getSexo() {
		return sexo;
	}

	public void setSexo(char sexo) {
		this.sexo = sexo;
	}

	public double calcularImc() {
	    return peso / (altura * altura);
	} public String classificarImcPorSexo() {
	    double imc = calcularImc();

	    if (sexo == 'M' || sexo == 'm') {

	        if (imc < 20) {
	            return "Homem abaixo do peso ideal";
	        } else if (imc <= 25) {
	            return "Homem com peso ideal";
	        } else {
	            return "Homem acima do peso";
	        }

	    } else if (sexo == 'F' || sexo == 'f') {

	        if (imc < 18.5) {
	            return "Mulher abaixo do peso ideal";
	        } else if (imc <= 24) {
	            return "Mulher com peso ideal";
	        } else {
	            return "Mulher acima do peso";
	        }

	    } else {
	        return "Sexo não identificado";
	    }
	}
	
   //todas as classses que viram modelo no java viram tabela no sql(vulgo create table)
  
	 public String toString() {
	        return "Aluno [matricula=" + matricula +", nome=" + nome + ", idade=" + idade + ", sexo=" + sexo + ", peso=" + peso +
	                ", altura=" + altura + ", objetivo=" + objetivo + "]";
	    
	 }
}