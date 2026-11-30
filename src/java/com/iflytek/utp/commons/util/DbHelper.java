/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util;

import com.alibaba.fastjson.JSONObject;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.dao.pojo.DBParam;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.compress.utils.Lists;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DbHelper {
    private static final Logger LOGGER = LoggerFactory.getLogger(DbHelper.class);
    private static final ThreadLocal<Connection> threadLocal = new ThreadLocal();

    public static synchronized Connection getConnection(String password, String dbPath) throws SQLException {
        if (threadLocal.get() != null) {
            return threadLocal.get();
        }
        Connection connection = DriverManager.getConnection("jdbc:sqlite:file:" + dbPath + "?cipher=aes256cbc", "", password);
        threadLocal.set(connection);
        return connection;
    }

    public static synchronized void closeConnection(Connection connection) {
        if (Objects.nonNull(connection)) {
            try {
                if (!connection.isClosed()) {
                    connection.close();
                }
                threadLocal.remove();
            }
            catch (SQLException throwables) {
                LOGGER.error("\u5173\u95eddb\u8fde\u63a5\u5f02\u5e38\uff1b" + throwables.getMessage());
            }
        }
    }

    public static synchronized Integer dbConnectionUpdate(String sql, DBParam dbParam) {
        return DbHelper.dbConnectionUpdate(sql, null, null, dbParam);
    }

    public static synchronized Integer dbConnectionUpdate(String sql, String password, String dbPath, DBParam dbParam) {
        Connection connection = null;
        Statement statement = null;
        int result = 0;
        try {
            connection = DbHelper.getConnection(password, dbPath);
            statement = connection.prepareStatement(sql);
            statement.setQueryTimeout(30);
            if (CollectionUtils.isNotEmpty(dbParam)) {
                DbHelper.setParam(dbParam, (PreparedStatement)statement);
            }
            result = statement.executeUpdate();
        }
        catch (SQLException e) {
            try {
                if (!connection.getAutoCommit()) {
                    connection.rollback();
                }
            }
            catch (SQLException throwables) {
                LOGGER.error(throwables.getMessage());
                throw new BusinessError("\u63d2\u5165\u5f02\u5e38\uff01");
            }
            LOGGER.error(e.getMessage());
            throw new BusinessError("\u63d2\u5165\u5f02\u5e38\uff01");
        }
        finally {
            try {
                if (statement != null) {
                    statement.close();
                }
                if (connection != null && connection.getAutoCommit() && !connection.isClosed()) {
                    DbHelper.closeConnection(connection);
                }
            }
            catch (SQLException e) {
                LOGGER.error(e.getMessage());
            }
        }
        return result;
    }

    public static <T> List<T> dbQuery(String sql, DBParam dbParam, Class<T> clazz) {
        return DbHelper.dbQuery(sql, null, null, dbParam, clazz);
    }

    public static <T> List<T> dbQuery(String sql, Class<T> clazz) {
        return DbHelper.dbQuery(sql, null, null, null, clazz);
    }

    public static <T> List<T> dbQuery(String sql, String password, String dbPath, Class<T> clazz) {
        return DbHelper.dbQuery(sql, password, dbPath, null, clazz);
    }

    public static <T> T dbQueryOne(String sql, DBParam dbParam, Class<T> clazz) {
        List<T> ts = DbHelper.dbQuery(sql, null, null, dbParam, clazz);
        return CollectionUtils.isEmpty(ts) ? null : (T)ts.get(0);
    }

    public static <T> T dbQueryOne(String sql, String password, String dbPath, DBParam dbParam, Class<T> clazz) {
        List<T> ts = DbHelper.dbQuery(sql, password, dbPath, dbParam, clazz);
        return CollectionUtils.isEmpty(ts) ? null : (T)ts.get(0);
    }

    public static <T> List<T> dbQuery(String sql, String password, String dbPath, DBParam dbParam, Class<T> clazz) {
        Connection connection = null;
        ResultSet rs = null;
        PreparedStatement statement = null;
        ArrayList<T> result = Lists.newArrayList();
        try {
            Cloneable m;
            connection = DbHelper.getConnection(password, dbPath);
            statement = connection.prepareStatement(sql);
            statement.setQueryTimeout(30);
            if (CollectionUtils.isNotEmpty(dbParam)) {
                DbHelper.setParam(dbParam, statement);
            }
            rs = statement.executeQuery();
            while (rs.next()) {
                m = new HashMap();
                ResultSetMetaData setMetaData = rs.getMetaData();
                for (int i = 1; i < setMetaData.getColumnCount() + 1; ++i) {
                    String label = setMetaData.getColumnLabel(i);
                    m.put(label, rs.getObject(i));
                }
                T t = JSONObject.parseObject(JSONObject.toJSONString(m), clazz);
                result.add(t);
            }
            m = result;
            return m;
        }
        catch (SQLException e) {
            LOGGER.error(e.getMessage());
            throw new BusinessError("\u67e5\u8be2\u6216\u8f6c\u6362\u6570\u636e\u5f02\u5e38\uff01");
        }
        finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (statement != null) {
                    statement.close();
                }
                if (connection != null && connection.getAutoCommit() && !connection.isClosed()) {
                    DbHelper.closeConnection(connection);
                }
            }
            catch (SQLException e) {
                LOGGER.error(e.getMessage());
            }
        }
    }

    public static synchronized List<Map<String, Object>> dbConnectionSelect(String sql, String password, String dbPath) {
        return DbHelper.dbConnectionSelect(sql, password, dbPath, null);
    }

    public static synchronized List<Map<String, Object>> dbConnectionSelect(String sql, String password, String dbPath, DBParam dbParam) {
        Connection connection = null;
        ResultSet rs = null;
        PreparedStatement statement = null;
        ArrayList<ArrayList<Map<String, Object>>> list = Lists.newArrayList();
        try {
            ArrayList<Map<String, Object>> m;
            connection = DbHelper.getConnection(password, dbPath);
            statement = connection.prepareStatement(sql);
            statement.setQueryTimeout(30);
            if (CollectionUtils.isNotEmpty(dbParam)) {
                DbHelper.setParam(dbParam, statement);
            }
            rs = statement.executeQuery();
            while (rs.next()) {
                m = new HashMap();
                ResultSetMetaData setMetaData = rs.getMetaData();
                for (int i = 1; i < setMetaData.getColumnCount() + 1; ++i) {
                    String label = setMetaData.getColumnLabel(i);
                    m.put(label, rs.getObject(i));
                }
                list.add(m);
            }
            m = list;
            return m;
        }
        catch (SQLException e) {
            LOGGER.error(e.getMessage());
            throw new BusinessError("\u67e5\u8be2\u6216\u8f6c\u6362\u6570\u636e\u5f02\u5e38\uff01");
        }
        finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (statement != null) {
                    statement.close();
                }
                if (connection != null && connection.getAutoCommit() && !connection.isClosed()) {
                    DbHelper.closeConnection(connection);
                }
            }
            catch (SQLException e) {
                LOGGER.error(e.getMessage());
            }
        }
    }

    public static synchronized Integer dbSelectCount(String sql, String password, String dbPath) {
        return DbHelper.dbSelectCount(sql, password, dbPath, null);
    }

    public static synchronized Integer dbSelectCount(String sql, String password, String dbPath, DBParam dbParam) {
        Connection connection = null;
        Statement statement = null;
        int anInt = 0;
        try {
            connection = DbHelper.getConnection(password, dbPath);
            statement = connection.prepareStatement(sql);
            statement.setQueryTimeout(30);
            if (CollectionUtils.isNotEmpty(dbParam)) {
                DbHelper.setParam(dbParam, (PreparedStatement)statement);
            }
            try (ResultSet rs = statement.executeQuery();){
                anInt = rs.getInt(1);
            }
        }
        catch (SQLException e) {
            LOGGER.error(e.getMessage());
            throw new BusinessError("\u67e5\u8be2\u6570\u91cf\u5f02\u5e38\uff01");
        }
        finally {
            try {
                if (statement != null) {
                    statement.close();
                }
                if (connection != null && connection.getAutoCommit() && !connection.isClosed()) {
                    DbHelper.closeConnection(connection);
                }
            }
            catch (SQLException e) {
                LOGGER.error(e.getMessage());
            }
        }
        return anInt;
    }

    public static synchronized boolean batchInsert(String sql, List<DBParam> dbParams) {
        return DbHelper.batchInsert(sql, null, null, dbParams);
    }

    public static synchronized boolean batchInsert(String sql, String password, String dbPath, List<DBParam> dbParams) {
        Connection connection = null;
        Statement statement = null;
        try {
            connection = DbHelper.getConnection(password, dbPath);
            statement = connection.prepareStatement(sql);
            statement.setQueryTimeout(30);
            int batchSize = 1000;
            int count = 0;
            for (DBParam dbParam : dbParams) {
                if (CollectionUtils.isNotEmpty(dbParam)) {
                    DbHelper.setParam(dbParam, (PreparedStatement)statement);
                }
                statement.addBatch();
                if (++count % 1000 != 0) continue;
                statement.executeBatch();
            }
            int[] ints = statement.executeBatch();
            boolean bl = true;
            return bl;
        }
        catch (SQLException e) {
            LOGGER.error(e.getMessage());
            try {
                connection.rollback();
            }
            catch (SQLException e1) {
                LOGGER.error(e1.getMessage());
            }
            throw new BusinessError("execute sql error");
        }
        finally {
            try {
                if (statement != null) {
                    statement.close();
                }
                if (connection != null && connection.getAutoCommit() && !connection.isClosed()) {
                    DbHelper.closeConnection(connection);
                }
            }
            catch (SQLException e) {
                LOGGER.error(e.getMessage());
            }
        }
    }

    public static synchronized boolean batchInsertV2(String sql, String password, String dbPath, List<DBParam> dbParams) {
        Connection connection = null;
        Statement statement = null;
        try {
            connection = DriverManager.getConnection("jdbc:sqlite:file:" + dbPath + "?cipher=aes256cbc", "", password);
            statement = connection.prepareStatement(sql);
            statement.setQueryTimeout(30);
            int batchSize = 1000;
            int count = 0;
            for (DBParam dbParam : dbParams) {
                if (CollectionUtils.isNotEmpty(dbParam)) {
                    DbHelper.setParam(dbParam, (PreparedStatement)statement);
                }
                statement.addBatch();
                if (++count % 1000 != 0) continue;
                statement.executeBatch();
            }
            int[] ints = statement.executeBatch();
            boolean bl = true;
            return bl;
        }
        catch (SQLException e) {
            LOGGER.error(e.getMessage());
            try {
                connection.rollback();
            }
            catch (SQLException e1) {
                LOGGER.error(e1.getMessage());
            }
            throw new BusinessError("execute sql error");
        }
        finally {
            try {
                if (statement != null) {
                    statement.close();
                }
                if (connection != null && connection.getAutoCommit() && !connection.isClosed()) {
                    DbHelper.closeConnection(connection);
                }
            }
            catch (SQLException e) {
                LOGGER.error(e.getMessage());
            }
        }
    }

    private static void setParam(DBParam dbParam, PreparedStatement statement) throws SQLException {
        int index = 0;
        for (Object o : dbParam) {
            ++index;
            if (Objects.isNull(o)) {
                statement.setNull(index, 12);
                continue;
            }
            switch (o.getClass().getSimpleName().toLowerCase()) {
                case "string": {
                    statement.setString(index, (String)o);
                    break;
                }
                case "integer": {
                    statement.setInt(index, (Integer)o);
                    break;
                }
                case "byte[]": {
                    statement.setBytes(index, (byte[])o);
                    break;
                }
            }
        }
    }
}

