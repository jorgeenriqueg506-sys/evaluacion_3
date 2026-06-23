package vista;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.UIDefaults;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import entidad.Colegio;
import model.ColegioModel;
import util.ValidateUtil;

public class FrmCrudColegio extends JFrame implements ActionListener, MouseListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtFechaCreacion;
	private JTextField txtDistrito;
	private JTextField txtDireccion;
	private JTextField txtRuc;
	private JTextField txtNombre;
	private JTextField txtCodigo;
	private JTextField txtCantidadAlumnos;
	private JTable table;
	private JButton btnListar;
	private JButton btnBuscar;
	private JButton btnRegistrar;
	private JButton btnActualizar;
	private JButton btnEliminar; // Unificado a un solo botón
	private JButton btnLimpiar;
	private JCheckBox chkEstado;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FrmCrudColegio frame = new FrmCrudColegio();
					frame.setVisible(true);
					frame.setLocationRelativeTo(null);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public FrmCrudColegio() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1337, 504);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblMantenimientoColegio = new JLabel("Mantenimiento Colegio");
		lblMantenimientoColegio.setHorizontalAlignment(SwingConstants.CENTER);
		lblMantenimientoColegio.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblMantenimientoColegio.setBounds(31, 26, 1219, 34);
		contentPane.add(lblMantenimientoColegio);

		// --- CAMPOS ETIQUETAS E INPUTS ---
		JLabel lblCodigo = new JLabel("Código");
		lblCodigo.setBounds(31, 93, 101, 14);
		contentPane.add(lblCodigo);

		txtCodigo = new JTextField();
		txtCodigo.setColumns(10);
		txtCodigo.setBounds(163, 90, 143, 20);
		contentPane.add(txtCodigo);

		JLabel lblNombre = new JLabel("Nombre");
		lblNombre.setBounds(31, 131, 101, 14);
		contentPane.add(lblNombre);

		txtNombre = new JTextField();
		txtNombre.setColumns(10);
		txtNombre.setBounds(163, 128, 222, 20);
		contentPane.add(txtNombre);

		JLabel lblRuc = new JLabel("RUC");
		lblRuc.setBounds(31, 169, 73, 14);
		contentPane.add(lblRuc);

		txtRuc = new JTextField();
		txtRuc.setColumns(10);
		txtRuc.setBounds(163, 166, 143, 20);
		contentPane.add(txtRuc);

		JLabel lblDireccion = new JLabel("Dirección");
		lblDireccion.setBounds(31, 207, 78, 14);
		contentPane.add(lblDireccion);

		txtDireccion = new JTextField();
		txtDireccion.setColumns(10);
		txtDireccion.setBounds(163, 204, 222, 20);
		contentPane.add(txtDireccion);

		JLabel lblFechaCreacion = new JLabel("Fecha Creación");
		lblFechaCreacion.setBounds(31, 245, 108, 14);
		contentPane.add(lblFechaCreacion);

		txtFechaCreacion = new JTextField();
		txtFechaCreacion.setColumns(10);
		txtFechaCreacion.setBounds(163, 242, 143, 20);
		contentPane.add(txtFechaCreacion);

		JLabel lblDistrito = new JLabel("Distrito");
		lblDistrito.setBounds(31, 283, 108, 14);
		contentPane.add(lblDistrito);

		txtDistrito = new JTextField();
		txtDistrito.setColumns(10);
		txtDistrito.setBounds(163, 280, 143, 20);
		contentPane.add(txtDistrito);

		JLabel lblCantidadAlumnos = new JLabel("Cant. Alumnos");
		lblCantidadAlumnos.setBounds(31, 321, 108, 14);
		contentPane.add(lblCantidadAlumnos);

		txtCantidadAlumnos = new JTextField();
		txtCantidadAlumnos.setColumns(10);
		txtCantidadAlumnos.setBounds(163, 318, 143, 20);
		contentPane.add(txtCantidadAlumnos);

		chkEstado = new JCheckBox("Activo");
		chkEstado.setBounds(159, 355, 97, 23);
		contentPane.add(chkEstado);

		// --- BOTONES ---
		btnListar = new JButton("Listar Todos");
		btnListar.addActionListener(this);
		btnListar.setBounds(433, 93, 132, 23);
		contentPane.add(btnListar);

		btnBuscar = new JButton("Buscar");
		btnBuscar.addActionListener(this);
		btnBuscar.setBounds(433, 132, 132, 23);
		contentPane.add(btnBuscar);

		btnRegistrar = new JButton("Registrar");
		btnRegistrar.addActionListener(this);
		btnRegistrar.setBounds(433, 171, 132, 23);
		contentPane.add(btnRegistrar);

		btnActualizar = new JButton("Actualizar");
		btnActualizar.addActionListener(this);
		btnActualizar.setBounds(433, 210, 132, 23);
		contentPane.add(btnActualizar);

		btnEliminar = new JButton("Eliminar");
		btnEliminar.addActionListener(this);
		btnEliminar.setBounds(433, 249, 132, 23);
		contentPane.add(btnEliminar);

		btnLimpiar = new JButton("Limpiar");
		btnLimpiar.addActionListener(this);
		btnLimpiar.setBounds(433, 288, 132, 23);
		contentPane.add(btnLimpiar);

		// --- TABLA Y CONTENEDOR ---
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(606, 71, 691, 340);
		contentPane.add(scrollPane);

		table = new JTable();
		table.addMouseListener(this);
		table.setModel(new DefaultTableModel(new Object[][] {},
				new String[] { "Código", "Nombre", "RUC", "Dirección", "F. Creación", "Distrito", "Alumnos", "Estado" }));

		table.getColumnModel().getColumn(0).setPreferredWidth(40);
		table.getColumnModel().getColumn(1).setPreferredWidth(120);
		table.getColumnModel().getColumn(2).setPreferredWidth(70);
		table.getColumnModel().getColumn(3).setPreferredWidth(120);
		table.getColumnModel().getColumn(4).setPreferredWidth(70);
		table.getColumnModel().getColumn(5).setPreferredWidth(70);
		table.getColumnModel().getColumn(6).setPreferredWidth(50);
		table.getColumnModel().getColumn(7).setPreferredWidth(50);
		
		table.getTableHeader().setReorderingAllowed(false);
		table.getTableHeader().setResizingAllowed(false);
		table.setRowSelectionAllowed(true);
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		table.setDefaultEditor(Object.class, null);

		DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
		centerRenderer.setHorizontalAlignment(JLabel.CENTER);

		table.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
		table.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
		table.getColumnModel().getColumn(4).setCellRenderer(centerRenderer);
		table.getColumnModel().getColumn(6).setCellRenderer(centerRenderer);
		table.getColumnModel().getColumn(7).setCellRenderer(centerRenderer);

		UIDefaults defaults = UIManager.getLookAndFeelDefaults();
		defaults.putIfAbsent("Table.alternateRowColor", new Color(176, 245, 215));

		scrollPane.setViewportView(table);
	}

	// --- MANEJO DE EVENTOS ---
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnLimpiar) do_btnLimpiar_actionPerformed(e);
		if (e.getSource() == btnEliminar) do_btnEliminar_actionPerformed(e);
		if (e.getSource() == btnActualizar) do_btnActualizar_actionPerformed(e);
		if (e.getSource() == btnRegistrar) do_btnRegistrar_actionPerformed(e);
		if (e.getSource() == btnBuscar) do_btnBuscar_actionPerformed(e);
		if (e.getSource() == btnListar) do_btnListar_actionPerformed(e);
	}

	protected void do_btnListar_actionPerformed(ActionEvent e) { listarTodos(); }
	protected void do_btnBuscar_actionPerformed(ActionEvent e) { buscar(); }
	
	protected void do_btnRegistrar_actionPerformed(ActionEvent e) {
		registrar();
		listarTodos();
	}

	protected void do_btnActualizar_actionPerformed(ActionEvent e) {
		actualizar();
		listarTodos();
	}

	protected void do_btnEliminar_actionPerformed(ActionEvent e) {
		eliminar();
		listarTodos();
		limpiar();
	}

	protected void do_btnLimpiar_actionPerformed(ActionEvent e) { limpiar(); }

	public void mouseClicked(MouseEvent e) {
		if (e.getSource() == table) do_table_mouseClicked(e);
	}

	public void mouseEntered(MouseEvent e) {}
	public void mouseExited(MouseEvent e) {}
	public void mousePressed(MouseEvent e) {}
	public void mouseReleased(MouseEvent e) {}

	protected void do_table_mouseClicked(MouseEvent e) { seleccionarFila(); }

	// --- MÉTODOS LÓGICOS DEL CRUD ---
	void seleccionarFila() {
		int fila = table.getSelectedRow();
		txtCodigo.setText(table.getValueAt(fila, 0).toString());
		txtNombre.setText(table.getValueAt(fila, 1).toString());
		txtRuc.setText(table.getValueAt(fila, 2).toString());
		txtDireccion.setText(table.getValueAt(fila, 3).toString());
		txtFechaCreacion.setText(table.getValueAt(fila, 4).toString());
		txtDistrito.setText(table.getValueAt(fila, 5).toString());
		txtCantidadAlumnos.setText(table.getValueAt(fila, 6).toString());
		
		String estado = table.getValueAt(fila, 7).toString();
		chkEstado.setSelected("Activo".equalsIgnoreCase(estado));
	}

	void listarTodos() {
		DefaultTableModel dtm = (DefaultTableModel) table.getModel();
		dtm.setRowCount(0);

		ColegioModel model = new ColegioModel();
		List<Colegio> lista = model.listaTodos();
		for (Colegio c : lista) {
			Object[] rowData = { 
				c.getIdcolegio(), 
				c.getNombre(), 
				c.getRuc(), 
				c.getDireccion(),
				c.getFecha_Creacion(), 
				c.getDistrito(), 
				c.getCantidad_Alumnos(),
				c.getEstado() == 1 ? "Activo" : "Inactivo" 
			};
			dtm.addRow(rowData);
		}
	}

	void buscar() {
		String codigo = txtCodigo.getText().trim();
		if (codigo.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Seleccione un colegio o ingrese un código válido");
			return;
		}
		ColegioModel model = new ColegioModel();
		Colegio obj = model.buscaColegio(Integer.parseInt(codigo));
		if (obj == null) {
			JOptionPane.showMessageDialog(this, "No existe el colegio con código " + codigo);
			limpiar();
			return;
		}
		txtCodigo.setText(String.valueOf(obj.getIdcolegio()));
		txtNombre.setText(obj.getNombre());
		txtRuc.setText(obj.getRuc());
		txtDireccion.setText(obj.getDireccion());
		txtFechaCreacion.setText(obj.getFecha_Creacion().format(DateTimeFormatter.ISO_LOCAL_DATE));
		txtDistrito.setText(obj.getDistrito());
		txtCantidadAlumnos.setText(String.valueOf(obj.getCantidad_Alumnos()));
		chkEstado.setSelected(obj.getEstado() == 1);

		DefaultTableModel dtm = (DefaultTableModel) table.getModel();
		dtm.setRowCount(0);

		Object[] rowData = { 
			obj.getIdcolegio(), 
			obj.getNombre(), 
			obj.getRuc(), 
			obj.getDireccion(),
			obj.getFecha_Creacion(), 
			obj.getDistrito(), 
			obj.getCantidad_Alumnos(),
			obj.getEstado() == 1 ? "Activo" : "Inactivo" 
		};
		dtm.addRow(rowData);
	}

	void registrar() {
		String nombre = txtNombre.getText().trim();
		String ruc = txtRuc.getText().trim();
		String direccion = txtDireccion.getText().trim();
		String fechaCreacion = txtFechaCreacion.getText().trim();
		String distrito = txtDistrito.getText().trim();
		String cantidadAlumnos = txtCantidadAlumnos.getText().trim();

		if (!nombre.matches(ValidateUtil.TEXTO_40)) {
			JOptionPane.showMessageDialog(this, "El nombre no es válido. Debe tener de 1 a 40 caracteres.");
			return;
		}
		if (!ruc.matches(ValidateUtil.RUC)) {
			JOptionPane.showMessageDialog(this, "El RUC no es válido. Debe tener exactamente 11 dígitos.");
			return;
		}
		if (direccion.isEmpty() || direccion.length() > 50) {
			JOptionPane.showMessageDialog(this, "La dirección es obligatoria y de máximo 50 caracteres.");
			return;
		}
		if (!fechaCreacion.matches(ValidateUtil.DATE_YYYY_MM_DD)) {
			JOptionPane.showMessageDialog(this, "La fecha no es válida. Use el formato YYYY-MM-DD.");
			return;
		}
		if (!distrito.matches(ValidateUtil.TEXTO_30)) {
			JOptionPane.showMessageDialog(this, "El distrito no es válido. Debe tener de 1 a 30 caracteres.");
			return;
		}
		if (!cantidadAlumnos.matches(ValidateUtil.ENTERO_MAS_UN_DIGITO)) {
			JOptionPane.showMessageDialog(this, "La cantidad de alumnos debe ser un número entero positivo.");
			return;
		}

		Colegio obj = new Colegio();
		obj.setNombre(nombre);
		obj.setRuc(ruc);
		obj.setDireccion(direccion);
		obj.setFecha_Creacion(LocalDate.parse(fechaCreacion));
		obj.setDistrito(distrito);
		obj.setCantidad_Alumnos(Integer.parseInt(cantidadAlumnos));
		obj.setEstado(chkEstado.isSelected() ? 1 : 0);

		ColegioModel model = new ColegioModel();
		int salida = model.insertaColegio(obj);

		if (salida > 0) {
			JOptionPane.showMessageDialog(this, "Colegio registrado correctamente.");
			limpiar();
		} else {
			JOptionPane.showMessageDialog(this, "Error al registrar el colegio.");
		}
	}

	void actualizar() {
		String codigo = txtCodigo.getText().trim();
		String nombre = txtNombre.getText().trim();
		String ruc = txtRuc.getText().trim();
		String direccion = txtDireccion.getText().trim();
		String fechaCreacion = txtFechaCreacion.getText().trim();
		String distrito = txtDistrito.getText().trim();
		String cantidadAlumnos = txtCantidadAlumnos.getText().trim();

		if (codigo.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Seleccione un colegio o ingrese un código válido.");
			return;
		}
		if (!nombre.matches(ValidateUtil.TEXTO_40)) {
			JOptionPane.showMessageDialog(this, "El nombre no es válido. Debe tener de 1 a 40 caracteres.");
			return;
		}
		if (!ruc.matches(ValidateUtil.RUC)) {
			JOptionPane.showMessageDialog(this, "El RUC no es válido. Debe tener exactamente 11 dígitos.");
			return;
		}
		if (direccion.isEmpty() || direccion.length() > 50) {
			JOptionPane.showMessageDialog(this, "La dirección es obligatoria y de máximo 50 caracteres.");
			return;
		}
		if (!fechaCreacion.matches(ValidateUtil.DATE_YYYY_MM_DD)) {
			JOptionPane.showMessageDialog(this, "La fecha no es válida. Use el formato YYYY-MM-DD.");
			return;
		}
		if (!distrito.matches(ValidateUtil.TEXTO_30)) {
			JOptionPane.showMessageDialog(this, "El distrito no es válido. Debe tener de 1 a 30 caracteres.");
			return;
		}
		if (!cantidadAlumnos.matches(ValidateUtil.ENTERO_MAS_UN_DIGITO)) {
			JOptionPane.showMessageDialog(this, "La cantidad de alumnos debe ser un número entero positivo.");
			return;
		}

		Colegio obj = new Colegio();
		obj.setIdcolegio(Integer.parseInt(codigo));
		obj.setNombre(nombre);
		obj.setRuc(ruc);
		obj.setDireccion(direccion);
		obj.setFecha_Creacion(LocalDate.parse(fechaCreacion));
		obj.setDistrito(distrito);
		obj.setCantidad_Alumnos(Integer.parseInt(cantidadAlumnos));
		obj.setEstado(chkEstado.isSelected() ? 1 : 0);

		ColegioModel model = new ColegioModel();
		int salida = model.actualizaColegio(obj);

		if (salida > 0) {
			JOptionPane.showMessageDialog(this, "Colegio actualizado correctamente.");
			limpiar();
		} else {
			JOptionPane.showMessageDialog(this, "Error al actualizar el colegio.");
		}
	}

	void eliminar() {
		String codigo = txtCodigo.getText().trim();
		if (codigo.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Seleccione un colegio o ingrese un código válido.");
			return;
		}

		int confirm = JOptionPane.showConfirmDialog(this,
				"¿Confirma eliminar el colegio con código " + codigo + "?", "Confirmar eliminación",
				JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
		if (confirm != JOptionPane.YES_OPTION) {
			return;
		}

		ColegioModel model = new ColegioModel();
		int salida = model.eliminaColegio(Integer.parseInt(codigo));
		if (salida > 0) {
			JOptionPane.showMessageDialog(this, "Colegio eliminado de la base de datos.");
		} else {
			JOptionPane.showMessageDialog(this, "Error al eliminar el colegio.");
		}
	}

	void limpiar() {
		txtCodigo.setText("");
		txtNombre.setText("");
		txtRuc.setText("");
		txtDireccion.setText("");
		txtFechaCreacion.setText("");
		txtDistrito.setText("");
		txtCantidadAlumnos.setText("");
		chkEstado.setSelected(false);
		table.clearSelection();
	}
}