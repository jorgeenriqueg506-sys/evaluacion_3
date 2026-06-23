package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import entidad.Colegio;
import util.MySqlDBConexion;

public class ColegioModel {

	// INSERTAR
	public int insertaColegio(Colegio obj) {

		int salida = -1;

		Connection conn = null;
		PreparedStatement pstm = null;

		try {

			conn = MySqlDBConexion.getConexion();

			String sql = "INSERT INTO colegio(nombre,ruc,direccion,"
					+ "fecha_Creacion,distrito,cantidad_Alumnos,estado)"
					+ " VALUES(?,?,?,?,?,?,?)";

			pstm = conn.prepareStatement(sql);

			pstm.setString(1, obj.getNombre());
			pstm.setString(2, obj.getRuc());
			pstm.setString(3, obj.getDireccion());
			pstm.setDate(4, java.sql.Date.valueOf(obj.getFecha_Creacion()));
			pstm.setString(5, obj.getDistrito());
			pstm.setInt(6, obj.getCantidad_Alumnos());
			pstm.setInt(7, obj.getEstado());

			salida = pstm.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

			try {
				if (pstm != null)
					pstm.close();
				if (conn != null)
					conn.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}

		return salida;
	}

	// LISTAR TODOS
	public List<Colegio> listaTodos() {

		List<Colegio> lista = new ArrayList<Colegio>();

		Connection conn = null;
		PreparedStatement pstm = null;
		ResultSet rs = null;

		try {

			conn = MySqlDBConexion.getConexion();

			String sql = "SELECT * FROM colegio";

			pstm = conn.prepareStatement(sql);

			rs = pstm.executeQuery();

			while (rs.next()) {

				Colegio c = new Colegio();

				c.setIdcolegio(rs.getInt("idcolegio"));
				c.setNombre(rs.getString("nombre"));
				c.setRuc(rs.getString("ruc"));
				c.setDireccion(rs.getString("direccion"));
				c.setFecha_Creacion(
						rs.getDate("fecha_Creacion").toLocalDate());
				c.setDistrito(rs.getString("distrito"));
				c.setCantidad_Alumnos(
						rs.getInt("cantidad_Alumnos"));
				c.setEstado(rs.getInt("estado"));

				lista.add(c);
			}

		} catch (Exception e) {
			e.printStackTrace();

		} finally {

			try {
				if (rs != null)
					rs.close();
				if (pstm != null)
					pstm.close();
				if (conn != null)
					conn.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}

		return lista;
	}

	// BUSCAR
	public Colegio buscaColegio(int id) {

		Colegio c = null;

		Connection conn = null;
		PreparedStatement pstm = null;
		ResultSet rs = null;

		try {

			conn = MySqlDBConexion.getConexion();

			String sql = "SELECT * FROM colegio WHERE idcolegio = ?";

			pstm = conn.prepareStatement(sql);

			pstm.setInt(1, id);

			rs = pstm.executeQuery();

			if (rs.next()) {

				c = new Colegio();

				c.setIdcolegio(rs.getInt("idcolegio"));
				c.setNombre(rs.getString("nombre"));
				c.setRuc(rs.getString("ruc"));
				c.setDireccion(rs.getString("direccion"));
				c.setFecha_Creacion(
						rs.getDate("fecha_Creacion").toLocalDate());
				c.setDistrito(rs.getString("distrito"));
				c.setCantidad_Alumnos(
						rs.getInt("cantidad_Alumnos"));
				c.setEstado(rs.getInt("estado"));
			}

		} catch (Exception e) {
			e.printStackTrace();

		} finally {

			try {
				if (rs != null)
					rs.close();
				if (pstm != null)
					pstm.close();
				if (conn != null)
					conn.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}

		return c;
	}

	// ACTUALIZAR
	public int actualizaColegio(Colegio obj) {

		int salida = -1;

		Connection conn = null;
		PreparedStatement pstm = null;

		try {

			conn = MySqlDBConexion.getConexion();

			String sql = "UPDATE colegio SET "
					+ "nombre=?,"
					+ "ruc=?,"
					+ "direccion=?,"
					+ "fecha_Creacion=?,"
					+ "distrito=?,"
					+ "cantidad_Alumnos=?,"
					+ "estado=? "
					+ "WHERE idcolegio=?";

			pstm = conn.prepareStatement(sql);

			pstm.setString(1, obj.getNombre());
			pstm.setString(2, obj.getRuc());
			pstm.setString(3, obj.getDireccion());
			pstm.setDate(4,
					java.sql.Date.valueOf(obj.getFecha_Creacion()));
			pstm.setString(5, obj.getDistrito());
			pstm.setInt(6, obj.getCantidad_Alumnos());
			pstm.setInt(7, obj.getEstado());
			pstm.setInt(8, obj.getIdcolegio());

			salida = pstm.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();

		} finally {

			try {
				if (pstm != null)
					pstm.close();
				if (conn != null)
					conn.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}

		return salida;
	}

	// ELIMINAR
	public int eliminaColegio(int id) {

		int salida = -1;

		Connection conn = null;
		PreparedStatement pstm = null;

		try {

			conn = MySqlDBConexion.getConexion();

			String sql = "DELETE FROM colegio WHERE idcolegio=?";

			pstm = conn.prepareStatement(sql);

			pstm.setInt(1, id);

			salida = pstm.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();

		} finally {

			try {
				if (pstm != null)
					pstm.close();
				if (conn != null)
					conn.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}

		return salida;
	}
}