//package CrudExample;
//
//import java.io.IOException;
//
//@Service
//public class Sevice {
//    @Autowired
//    private TblUsersRepository tblUsersRepository;
//
//    public TblUsers createUser(TblUsers user, MultipartFile file) throws IOException {
//
//        user.setStatus("Active");
//        return tblUsersRepository.save(user);
//    }
//
//    public Page<TblUsers> getAllActiveUsers(int page, int size, String sortBy, String sortDir) {
//        Pageable pageable = PageRequest.of(page, size, "ASC");
//        return tblUsersRepository.findByStatusIgnoreCase("Active", pageable);
//    }
//
//    public TblUsers updateUser(Long id, TblUsers updatedUser) throws IOException {
//        TblUsers existingUser = tblUsersRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//        existingUser.setContFirstName(updatedUser.getContFirstName());
//        return tblUsersRepository.save(existingUser);
//
//        public void deleteUser(Long id) {
//            tblUsersRepository.deleteById(id);
//        }
//}
