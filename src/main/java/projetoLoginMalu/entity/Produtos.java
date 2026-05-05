package projetoLoginMalu.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "produtos")
public class Produtos {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotNull
	@NotBlank(message = "Campo obrigatório")
	private String descricao;

	@NotNull
	@NotBlank(message = "Campo obrigatório")
	private String nome;

	@NotNull
	@NotBlank(message = "Campo obrigatório")
	private String preco;

	@NotNull
	@NotBlank(message = "Campo obrigatório")
	private String url;

}
