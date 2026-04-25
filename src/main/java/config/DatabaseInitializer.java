package config;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

import model.Database;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.Statement;
import java.util.stream.Collectors;

@WebListener
public class DatabaseInitializer implements ServletContextListener {

    @SuppressWarnings("unused")
	@Override
    public void contextInitialized(ServletContextEvent sce) {
        
        try (Connection conn = Database.getConnection();
             BufferedReader reader = new BufferedReader(new InputStreamReader(
                     sce.getServletContext().getResourceAsStream("/WEB-INF/setup.sql")))) {
            
            if (reader == null) {
                return;
            }

            String sql = reader.lines().collect(Collectors.joining("\n"));
            
            String[] queries = sql.split(";");
            
            Statement st = conn.createStatement();
            for (String query : queries) {
                if (!query.trim().isEmpty()) {
                    st.execute(query);
                }
            }
            
        } catch (Exception e) {
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
    	
    }
}