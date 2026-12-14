package dao; // Adapte selon le nom de ton package

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import utils.UtilDb; // Adapte selon l'import de ta classe UtilDb

public class GenericDao {

    // =========================================================================
    // 1. CREATE (Insertion)
    // =========================================================================

    public static <T> void save(T entity) throws Exception {
        Connection conn = null;
        try {
            conn = UtilDb.getConnect();
            save(conn, entity);
        } catch (Exception e) {
            throw e;
        } finally {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        }
    }

    public static <T> void save(Connection conn, T entity) throws Exception {
        Class<?> clazz = entity.getClass();
        String tableName = clazz.getSimpleName().toLowerCase();
        List<Field> validFields = getValidFields(clazz);
        Field idField = getIdField(clazz);

        StringBuilder columns = new StringBuilder();
        StringBuilder placeholders = new StringBuilder();
        List<Object> values = new ArrayList<>();

        for (Field field : validFields) {
            if (field.equals(idField)) {
                continue;
            }

            field.setAccessible(true);
            Object value = field.get(entity);

            if (columns.length() > 0) {
                columns.append(", ");
                placeholders.append(", ");
            }
            columns.append(field.getName());
            placeholders.append("?");
            values.add(value);
        }

        String sql = "INSERT INTO " + tableName + " (" + columns + ") VALUES (" + placeholders + ")";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            for (int i = 0; i < values.size(); i++) {
                stmt.setObject(i + 1, values.get(i));
            }
            stmt.executeUpdate();
        }
    }

    // =========================================================================
    // 2. READ ALL (Tout récupérer)
    // =========================================================================

    public static <T> List<T> findAll(Class<T> clazz) throws Exception {
        Connection conn = null;
        try {
            conn = UtilDb.getConnect();
            return findAll(conn, clazz);
        } catch (Exception e) {
            throw e;
        } finally {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        }
    }

    public static <T> List<T> findAll(Connection conn, Class<T> clazz) throws Exception {
        String tableName = clazz.getSimpleName().toLowerCase();
        String sql = "SELECT * FROM " + tableName;
        List<T> results = new ArrayList<>();

        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                results.add(mapRowToObject(rs, clazz));
            }
        }
        return results;
    }

    // =========================================================================
    // 3. READ BY ID (Récupérer par identifiant)
    // =========================================================================

    public static <T> T findById(Class<T> clazz, Object id) throws Exception {
        Connection conn = null;
        try {
            conn = UtilDb.getConnect();
            return findById(conn, clazz, id);
        } catch (Exception e) {
            throw e;
        } finally {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        }
    }

    public static <T> T findById(Connection conn, Class<T> clazz, Object id) throws Exception {
        String tableName = clazz.getSimpleName().toLowerCase();
        Field idField = getIdField(clazz);
        String sql = "SELECT * FROM " + tableName + " WHERE " + idField.getName() + " = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setObject(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapRowToObject(rs, clazz);
                }
            }
        }
        return null;
    }

    // =========================================================================
    // 4. UPDATE (Mise à jour basée sur l'ID)
    // =========================================================================

    public static <T> void update(T entity) throws Exception {
        Connection conn = null;
        try {
            conn = UtilDb.getConnect();
            update(conn, entity);
        } catch (Exception e) {
            throw e;
        } finally {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        }
    }

    public static <T> void update(Connection conn, T entity) throws Exception {
        Class<?> clazz = entity.getClass();
        String tableName = clazz.getSimpleName().toLowerCase();
        Field idField = getIdField(clazz);
        idField.setAccessible(true);
        Object idValue = idField.get(entity);

        if (idValue == null) {
            throw new IllegalArgumentException("Impossible de mettre à jour : l'identifiant est null.");
        }

        List<Field> validFields = getValidFields(clazz);
        StringBuilder setClause = new StringBuilder();
        List<Object> values = new ArrayList<>();

        for (Field field : validFields) {
            if (field.equals(idField)) continue; // Ne pas modifier la clé primaire

            field.setAccessible(true);
            if (setClause.length() > 0) {
                setClause.append(", ");
            }
            setClause.append(field.getName()).append(" = ?");
            values.add(field.get(entity));
        }

        String sql = "UPDATE " + tableName + " SET " + setClause + " WHERE " + idField.getName() + " = ?";
        values.add(idValue);

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            for (int i = 0; i < values.size(); i++) {
                stmt.setObject(i + 1, values.get(i));
            }
            stmt.executeUpdate();
        }
    }

    // =========================================================================
    // 5. DELETE (Suppression par identifiant)
    // =========================================================================

    public static <T> void delete(Class<T> clazz, Object id) throws Exception {
        Connection conn = null;
        try {
            conn = UtilDb.getConnect();
            delete(conn, clazz, id);
        } catch (Exception e) {
            throw e;
        } finally {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        }
    }

    public static <T> void delete(Connection conn, Class<T> clazz, Object id) throws Exception {
        String tableName = clazz.getSimpleName().toLowerCase();
        Field idField = getIdField(clazz);
        String sql = "DELETE FROM " + tableName + " WHERE " + idField.getName() + " = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setObject(1, id);
            stmt.executeUpdate();
        }
    }

    // =========================================================================
    // MÉTHODES UTILITAIRES INTERNES (Réflexion & Mapping)
    // =========================================================================

    private static List<Field> getValidFields(Class<?> clazz) {
        List<Field> fields = new ArrayList<>();
        for (Field field : clazz.getDeclaredFields()) {
            if (!Modifier.isStatic(field.getModifiers()) && !Modifier.isTransient(field.getModifiers())) {
                fields.add(field);
            }
        }
        return fields;
    }

    private static Field getIdField(Class<?> clazz) {
        List<Field> fields = getValidFields(clazz);
        String tableIdName = clazz.getSimpleName().toLowerCase(Locale.ROOT) + "_id";

        for (Field field : fields) {
            if (field.getName().equalsIgnoreCase(tableIdName)) {
                return field;
            }
        }

        for (Field field : fields) {
            if (field.getName().equalsIgnoreCase("id")) {
                return field;
            }
        }
        if (!fields.isEmpty()) {
            return fields.get(0);
        }
        throw new IllegalStateException("La classe " + clazz.getSimpleName() + " ne possède aucun attribut exploitable.");
    }

    private static <T> T mapRowToObject(ResultSet rs, Class<T> clazz) throws Exception {
        T instance = clazz.getDeclaredConstructor().newInstance();
        List<Field> fields = getValidFields(clazz);

        for (Field field : fields) {
            field.setAccessible(true);
            String columnName = field.getName();
            Object value = rs.getObject(columnName);

            if (value != null) {
                value = convertValue(value, field.getType());
                field.set(instance, value);
            }
        }
        return instance;
    }

    private static Object convertValue(Object value, Class<?> targetType) {
        if (targetType.isInstance(value)) {
            return value;
        }
        if (value instanceof Number) {
            Number num = (Number) value;
            if (targetType == int.class || targetType == Integer.class) return num.intValue();
            if (targetType == long.class || targetType == Long.class) return num.longValue();
            if (targetType == double.class || targetType == Double.class) return num.doubleValue();
            if (targetType == float.class || targetType == Float.class) return num.floatValue();
        }
        if (value instanceof Timestamp && targetType == java.time.LocalDateTime.class) {
            return ((Timestamp) value).toLocalDateTime();
        }
        if (value instanceof Date && targetType == java.time.LocalDate.class) {
            return ((Date) value).toLocalDate();
        }
        return value;
    }
}