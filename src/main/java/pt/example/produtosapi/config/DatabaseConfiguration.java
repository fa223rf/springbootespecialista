package pt.example.produtosapi.config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

@Configuration
public class DatabaseConfiguration {

	@Value("${spring.datasource.url}")
	String url;
	@Value("${spring.datasource.username}")
	String user;
	@Value("${spring.datasource.password}")
	String pass;
	@Value("${spring.datasource.driver-class-name}")
	String driver;
	
	@Bean
	public DataSource dataSource() {
		DriverManagerDataSource ds = new DriverManagerDataSource(url, user, pass);
		ds.setDriverClassName(driver);
		return ds;
	}
	
	@Bean
	@Primary
	public DataSource hikariDataSource() {
		HikariConfig config = new HikariConfig();
		config.setJdbcUrl(url);
		config.setUsername(user);
		config.setPassword(pass);
		config.setDriverClassName(driver);
		config.setMaximumPoolSize(10); //maximo de conexoes
		config.setMinimumIdle(1); //tamanho inicial da pool
		config.setPoolName("library-pool-db");
		config.setMaxLifetime(600000); //tempo máximo da conexão 10 minutos
		config.setConnectionTimeout(100000); // tempo para conseguir conexão
		config.setConnectionTestQuery("select 1"); //query de teste
		return new HikariDataSource(config);
	}
}
