package pt.example.produtosapi.security;

import java.util.Set;
import java.util.UUID;

import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.core.ClientAuthenticationMethod;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
import org.springframework.security.oauth2.server.authorization.settings.ClientSettings;
import org.springframework.security.oauth2.server.authorization.settings.TokenSettings;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import pt.example.produtosapi.service.ClientService;

@Component
@RequiredArgsConstructor
public class CustomRegisteredClientRepository implements RegisteredClientRepository {

	private final ClientService clientSrv;
	private final TokenSettings tokenSettings;
	private final ClientSettings clientSettings;

	@Override
	public void save(RegisteredClient registeredClient) {
	}

	@Override
	public RegisteredClient findById(String id) {
		var client = clientSrv.findById(UUID.fromString(id));
		return RegisteredClient.withId(id)
				.clientId(client.getClientId())
				.clientSecret(client.getClientSecret())
				.redirectUri(client.getRedirectURI())
				.scope(client.getScope())
//				.clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_BASIC)
				.authorizationGrantTypes(set -> set.addAll(Set.of(
						AuthorizationGrantType.AUTHORIZATION_CODE,
						AuthorizationGrantType.CLIENT_CREDENTIALS, // para client nao faz sentido usar o refresh_token
						AuthorizationGrantType.REFRESH_TOKEN))) // refresh_token funciona com o authorization code
				// refresh token serve para renovar o access_token quanto este expira. 
				.tokenSettings(tokenSettings)
				.clientSettings(clientSettings)
				.build();
	}

	@Override
	public RegisteredClient findByClientId(String clientId) {
		var client = clientSrv.obterPorClientId(clientId);
		if (client == null)
			return null;
		return RegisteredClient
				.withId(client.getId().toString())
				.clientId(client.getClientId())
				.clientSecret(client.getClientSecret())
				.redirectUri(client.getRedirectURI())
				.scope(client.getScope())
				.clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_BASIC)
				.authorizationGrantTypes(set -> set.addAll(Set.of(
						AuthorizationGrantType.AUTHORIZATION_CODE,
						AuthorizationGrantType.CLIENT_CREDENTIALS, // para client nao faz sentido usar o refresh_token
						AuthorizationGrantType.REFRESH_TOKEN))) // refresh_token funciona com o authorization code
				// refresh token serve para renovar o access_token quanto este expira. 
				.tokenSettings(tokenSettings)
				.clientSettings(clientSettings)
				.build();
	}

}
