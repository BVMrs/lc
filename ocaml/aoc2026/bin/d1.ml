(* Day 1 — starter.
   New day: cp bin/d1.ml bin/d2.ml, rename module Day1 -> Day2,
   change ~day:1 -> ~day:2, delete the placeholder solution. *)

open Core

(* ---------- parsing helpers (add per-day ones as needed) ---------- *)

(** Split a line on whitespace into ints; fails with a clear error. *)
let ints_of_line line =
  String.split line ~on:' '
  |> List.filter ~f:(fun t -> not (String.is_empty t))
  |> List.map ~f:(fun t ->
         try int_of_string t
         with _ -> failwith (Printf.sprintf "can't parse %S as int" t))

(** Split a line on one character, dropping empty pieces. *)
let split_on line c =
  String.split line ~on:c |> List.filter ~f:(fun t -> not (String.is_empty t))

(** Input as a char grid: (char array) array. *)
let grid lines =
  List.map lines ~f:(fun l -> Stdlib.Array.of_list (String.to_list l))

(* ---------- the puzzle ---------- *)

module IntMap = Stdlib.Map.Make(Int)   (* Stdlib Map has `update` (Core's doesn't) *)

module Day1 : sig
  val part1 : string list -> string
  val part2 : string list -> string
end = struct
  (* Placeholder: sum of every int in the input — proves the pipeline
     end-to-end. Replace with the real part 1. *)
  let counts xs =
    let m = IntMap.empty in
      Stdlib.List.fold_left (fun acc x -> IntMap.update x (fun c -> Some (Option.value ~default:0 c + 1)) acc)
      m xs

  let top3 m =
    IntMap.to_list m
    |> Stdlib.List.sort (fun (_, v1) (_, v2) -> Stdlib.compare v1 v2)
    |> Stdlib.List.fold_left (fun acc kv -> if Stdlib.List.length acc < 3 then kv :: acc else acc) []
    |> Stdlib.List.rev

  let part1 lines =
    let xs = Stdlib.List.map int_of_string lines in
    let val_counts = counts xs in
    let top = top3 val_counts in 
    let ans = Stdlib.List.fold_left (fun acc (k, _) -> acc * k) 1 top in
    string_of_int ans

  let part2 _lines = "TODO"
end

let () =
  let lines = Aoc_common.Aoc.input ~year:2026 ~day:1 in
  printf "part1: %s\n" (Day1.part1 lines);
  printf "part2: %s\n" (Day1.part2 lines)
