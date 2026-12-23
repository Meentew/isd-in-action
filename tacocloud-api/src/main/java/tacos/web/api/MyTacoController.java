package tacos.web.api;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import tacos.Taco;
import tacos.data.TacoRepository;

@RestController
@RequestMapping(path="/api/mytaco", produces="application/json")
@CrossOrigin(origins="http://tacocloud:8080")
public class MyTacoController {

  private final TacoRepository tacoRepo;

  public MyTacoController(TacoRepository tacoRepo) {
    this.tacoRepo = tacoRepo;
  }

  @PostMapping(consumes="application/json")
  @ResponseStatus(HttpStatus.CREATED)
  // Saves a taco submitted by the client.
  public Taco postTaco(@RequestBody Taco taco) {
    return tacoRepo.save(taco);
  }
}
