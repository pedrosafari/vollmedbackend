## ANOTATIONS - ANOTAÇÕES
1. Anotações do Spring Web
`@RequestMapping("/medicos")`
=> define que a classe está mapeada para a url[endpoint] /medicos.

`@RestController`
=> define que a classe é uma classe controladora no Spring.

`@GetMapping` 
=> define que o método será somente leitura.

`@PostMapping`
=> define que o método irá receber dados.

`@PutMapping`
=> atualiza alguma informação.

`@DeleteMapping`
=> deleta dados.

`@ResquestBody`
=> é utilizada quando você irá receber dados pelo simulador de requisição [insomnia] e informa que os dados serão enviados no corpo da requisição.

`@Autowired`
=> é utilizado quando você está aplicando a injeção de dependências, ou seja, o springboot sabe o que a classe (interface) possui de métodos e atributos.

`@Transactional`
=> é utilizado para que o método consiga realizar algum tipo de modelagem (alteração) no banco de dados.