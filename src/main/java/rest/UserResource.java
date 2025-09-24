package rest;

import domain.User;
import dto.UserCreateDto;
import dto.UserResponseDto;
import dto.UserUpdateDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import mapper.UserMapper;
import service.UserService;

import java.net.URI;
import java.util.List;

@Path("/users")
public class UserResource {

    private final UserService userService = new UserService();

    @Operation(summary = "Créer un utilisateur",
        description = "Crée un nouvel utilisateur avec les informations fournies.",
        responses = {
            @ApiResponse(responseCode = "201", description = "Utilisateur créé",
                content = @Content(schema = @Schema(implementation = UserResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Requête invalide"),
            @ApiResponse(responseCode = "500", description = "Erreur serveur")
        })
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response create(
            @RequestBody(required = true, content = @Content(schema = @Schema(implementation = UserCreateDto.class)))
            UserCreateDto payload
    ) {
        if (payload == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Utilisateur manquant").build();
        }

        if (payload.getName() == null || payload.getName().isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Le nom est obligatoire").build();
        }

        if (payload.getPassword() == null || payload.getPassword().isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Le mot de passe est obligatoire").build();
        }

        if (payload.getType() == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Le type est obligatoire").build();
        }

        User toPersist = new User();
        toPersist.setName(payload.getName());
        toPersist.setType(payload.getType());
        toPersist.setPassword(payload.getPassword());

        User created = userService.create(toPersist);

        return Response.created(URI.create("/users/" + created.getId())).build();
    }

    @Operation(summary = "Mettre à jour un utilisateur",
        description = "Met à jour les informations d'un utilisateur existant.",
        responses = {
            @ApiResponse(responseCode = "200", description = "Utilisateur mis à jour",
                content = @Content(schema = @Schema(implementation = UserResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Requête invalide"),
            @ApiResponse(responseCode = "500", description = "Erreur serveur")
        })
    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response update(
            @RequestBody(required = true, content = @Content(schema = @Schema(implementation = UserUpdateDto.class)))
            UserUpdateDto payload,
            @PathParam("id") Long id
    ){
        String name = payload.getName();
        String password = payload.getPassword();

        if (payload == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Utilisateur manquant").build();
        }

        if (id == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("L'id est obligatoire").build();
        }

        if (name == null || name.isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Le nom est obligatoire").build();
        }

        if (password == null || password.isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Le mot de passe est obligatoire").build();
        }

        User existing = userService.getById(id);
        if (existing == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Aucun utilisateur avec cet id n'existe").build();
        }

        existing.setName(payload.getName());
        existing.setPassword(payload.getPassword());

        User updated = userService.update(existing);

        return Response.created(URI.create("/users/" + updated.getId())).build();
    }

    @Operation(summary = "Récupérer un utilisateur",
        description = "Récupère les informations d'un utilisateur existant.",
        responses = {
                @ApiResponse(responseCode = "200", description = "Utilisateur récupéré",
                    content = @Content(schema = @Schema(implementation = UserResponseDto.class))),
                @ApiResponse(responseCode = "400", description = "Requête invalide"),
                @ApiResponse(responseCode = "404", description = "Ressource non trouvée"),
                @ApiResponse(responseCode = "500", description = "Erreur serveur")
        })
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response get(@PathParam("id") Long id){
        if (id == null || id <= 0) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("L'id est obligatoire").build();
        }

        User existing = userService.getById(id);
        if (existing == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Aucun utilisateur avec cet id n'existe").build();
        }

        UserResponseDto dto = UserMapper.INSTANCE.toDto(existing);

        return Response.ok(dto).build();
    }

    @Operation(summary = "Récupérer tout les utilisateurs",
    description = "Récupère les informations de tout les utilisateurs existants.",
    responses = {
            @ApiResponse(responseCode = "200", description = "Utilisateurs récupérés",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = UserResponseDto.class, type = "array"))),
            @ApiResponse(responseCode = "400", description = "Requête invalide"),
            @ApiResponse(responseCode = "404", description = "Ressource non trouvée"),
            @ApiResponse(responseCode = "500", description = "Erreur serveur")
    })
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAll(){
        List<User> users = userService.getAll();
        List<UserResponseDto> dtos = users.stream()
            .map(UserMapper.INSTANCE::toDto)
            .toList();

        return Response.ok(dtos).build();
    }

    @Operation(summary = "Supprimer un utilisateur",
    description = "Supprime un utilisateur existant.",
    responses = {
            @ApiResponse(responseCode = "204", description = "Utilisateur supprimé"),
            @ApiResponse(responseCode = "400", description = "Requête invalide"),
            @ApiResponse(responseCode = "404", description = "Ressource non trouvée"),
            @ApiResponse(responseCode = "500", description = "Erreur serveur")
    })
    @DELETE
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response delete(@PathParam("id") Long id){
        if (id == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("L'id est obligatoire").build();
        }

        User existing = userService.getById(id);
        if (existing == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Aucun utilisateur avec cet id n'existe").build();
        }

        userService.deleteById(id);

        return Response.noContent().build();
    }
}
