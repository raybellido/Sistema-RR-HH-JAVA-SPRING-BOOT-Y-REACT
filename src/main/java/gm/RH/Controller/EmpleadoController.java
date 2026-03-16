package gm.RH.Controller;

import gm.RH.exception.RecursoNoEncontradoException;
import gm.RH.model.Empleado;
import gm.RH.service.IEmpleadoServicio;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rh-app")
@CrossOrigin(value = "http://localhost:3000")
public class EmpleadoController {
    private final Logger logger =
            LoggerFactory.getLogger(EmpleadoController.class);

    @Autowired
    private IEmpleadoServicio empleadoService;

    @GetMapping("/empleados")
    public List<Empleado>obtenerEmpleados(){
        var empleados = empleadoService.listarEmpleado();
        empleados.forEach(empleado -> logger.info(empleado.toString()));
        return empleados;
    }

    @PostMapping("/empleados")
    public Empleado agregarEmpleado(@RequestBody Empleado empleado){
        logger.info("empleado a agregar: " + empleado);
        return empleadoService.guardarEmpleado(empleado);
    }

    @GetMapping("/empleados/{id}")
    public ResponseEntity<Empleado> obtenerEmpleadoPorId(@PathVariable Integer id){
       var empleado =  empleadoService.buscarEmpleadoPorId(id);
       if(empleado == null){
           throw new RecursoNoEncontradoException("No se encontro el id" + id);
       }
       return ResponseEntity.ok(empleado);

    }
}
