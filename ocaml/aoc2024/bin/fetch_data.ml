open Core
open Async
open Cohttp_async

let fetch_url uri =
  let%bind response, body = Client.get uri in
  let%bind body_string = Body.to_string body in
  printf "Status: %s\n" (Http.Status.to_string response.status);
  printf "Body:\n%s\n" body_string;
  Deferred.unit

let () =
  Command.async_spec
    ~summary:"Fetch a URL using Cohttp_async"
    Command.Spec.(
      empty
      +> anon ("uri" %: Uri.arg_type)
    )
    (fun uri () -> fetch_url uri)
  |> Command_unix.run