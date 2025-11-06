//package CrudExample;
//
//@RestController
//@RequestMapping("/users")
//public class UserController {
//
//    @Autowired
//    private UserDetailService userDetailService;
//
//    @PostMapping("/adduser", headers = {
//            "content-type=multipart/mixed", "content-type=multipart/form-data" })
//    public ResponseEntity<?> addUser( @RequestPart("user") TblUsers user,@RequestPart(value = "file", required = false) MultipartFile file){
//        TblUsers createdUser = userDetailService.createUser(user, file);
//        return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
//    }
//
//    @GetMapping("/active")
//    public Reponseentity<?> getActiveUsers( @RequestParam(defaultValue = "0") int page,
//                                            @RequestParam(defaultValue = "10") int size,
//                                            @RequestParam(defaultValue = "usrid") String sortBy,
//                                            @RequestParam(defaultValue = "asc") String sortDir)){
//        List<TblUsers> activeUsers = userDetailService.getActiveUsers();
//        Map<String, Object> response = new HashMap<>();
//        response.put("users", usersPage.getContent());
//        response.put("currentPage", usersPage.getNumber());
//        response.put("totalItems", usersPage.getTotalElements());
//        response.put("totalPages", usersPage.getTotalPages());
//
//        return ResponseEntity.ok(response);
//        return ResponseEntity.status(HttpStatus.Ok).body(response);
//    }
//
//    @PutMapping("/updateUsers/{usrid}"){
//        public Reponseentity<?> getUpdateUsers(@PathVariable(usrid) Long usrid){
//            TblUsers updatedUser = userDetailService.getupdatedUsers(usrid);
//            return ResponseEntity.status(HttpStatus.Ok).body(updatedUser);
//        }
//    }
//
//    @DeleteMapping("/deleteUsers/{usrid}"){
//        public Reponseentity<?> getRemovedUsers(@PathVariable(usrid) Long usrid){
//            TblUsers userRemoved = userDetailService.getRemovedUsers(usrid);
//            return ResponseEntity.status(HttpStatus.Ok).body(userRemoved);
//        }
//    }
//
//
//}
