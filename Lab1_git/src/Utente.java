public class Utente {

		private String nome;
		private String genero;
		private int idade;
		private float altura;
		private int peso;
		
	    public Utente(String nome, String genero, int idade, float altura, int peso) {
			this.nome= nome;
			this.genero=genero;
			this.idade=idade;
			this.altura=altura;
			this.peso=peso;
	    }
	    // Getters
	    public String getNome() {
	        return nome;
	    }

	    public String getGenero() {
	        return genero;
	    }

	    public int getIdade() {
	        return idade;
	    }

	    public float getAltura() {
	        return altura;
	    }

	    public int getPeso() {
	        return peso;
	    }

	    // Setters (só para idade, altura e peso)
	    public void setIdade(int idade) {
	        this.idade = idade;
	    }

	    public void setAltura(float altura) {
	        this.altura = altura;
	    }

	    public void setPeso(int peso) {
	        this.peso = peso;
	    }

	    // toString
	    @Override
	    public String toString() {
	        return "Utente{" +
	                "nome='" + nome + '\'' +
	                ", genero='" + genero + '\'' +
	                ", idade=" + idade +
	                ", altura=" + altura +
	                ", peso=" + peso +
	                '}';
	    }
	    // Método para calcular IMC
	    public float calcularIMC() {
	        return peso / (altura * altura);
	    }

	    // Método para imprimir IMC
	    public void imprimirIMC() {
	        System.out.println("IMC de " + nome + " = " + calcularIMC());
	    }

	}


		