package servlet;

import controller.ClientesController;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Clientes;

import java.io.IOException;
import java.util.ArrayList;

@WebServlet("/clientes")
public class ClientesServlet extends HttpServlet {

    private ClientesController clientesController;

    @Override
    public void init() {
        clientesController = new ClientesController();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if (accion == null) {
            accion = "listar";
        }

        switch (accion) {

            case "nuevo":
                mostrarFormulario(request, response);
                break;

            case "guardar":
                guardarCliente(request, response);
                break;

            case "editar":
                mostrarFormularioEditar(request, response);
                break;

            case "actualizar":
                actualizarCliente(request, response);
                break;

            case "eliminar":
                eliminarCliente(request, response);
                break;

            case "listar":
            default:
                listarClientes(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }

    private void listarClientes(HttpServletRequest request,
                                HttpServletResponse response)
            throws ServletException, IOException {

        ArrayList<Clientes> lista = clientesController.mostrar();

        request.setAttribute("listaClientes", lista);

        request.getRequestDispatcher("listar.jsp")
                .forward(request, response);
    }

    private void mostrarFormulario(HttpServletRequest request,
                                   HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("formulario.jsp")
                .forward(request, response);
    }

    private void guardarCliente(HttpServletRequest request,
                                HttpServletResponse response)
            throws IOException {

        String nombre = request.getParameter("nombre");
        String telefono = request.getParameter("telefono");
        String direccion = request.getParameter("direccion");

        Clientes cliente = new Clientes(
                0,
                nombre,
                telefono,
                direccion
        );

        clientesController.agregar(cliente);

        response.sendRedirect("clientes?accion=listar");
    }

    private void mostrarFormularioEditar(HttpServletRequest request,
                                         HttpServletResponse response)
            throws ServletException, IOException {



        request.getRequestDispatcher("formulario.jsp")
                .forward(request, response);
    }

    private void actualizarCliente(HttpServletRequest request,
                                   HttpServletResponse response)
            throws IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        String nombre = request.getParameter("nombre");
        String telefono = request.getParameter("telefono");
        String direccion = request.getParameter("direccion");

        Clientes cliente = new Clientes(
                id,
                nombre,
                telefono,
                direccion
        );

        clientesController.editar(cliente);

        response.sendRedirect("clientes?accion=listar");
    }

    private void eliminarCliente(HttpServletRequest request,
                                 HttpServletResponse response)
            throws IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        clientesController.eliminar(id);

        response.sendRedirect("clientes?accion=listar");
    }
}