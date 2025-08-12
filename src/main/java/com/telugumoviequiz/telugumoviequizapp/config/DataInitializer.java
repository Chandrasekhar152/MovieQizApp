package com.telugumoviequiz.telugumoviequizapp.config;

import com.telugumoviequiz.telugumoviequizapp.model.ERole;
import com.telugumoviequiz.telugumoviequizapp.model.Question;
import com.telugumoviequiz.telugumoviequizapp.model.Movie;
import com.telugumoviequiz.telugumoviequizapp.model.Role;
import com.telugumoviequiz.telugumoviequizapp.model.User;
import com.telugumoviequiz.telugumoviequizapp.repository.QuestionRepository;
import com.telugumoviequiz.telugumoviequizapp.repository.MovieRepository;
import com.telugumoviequiz.telugumoviequizapp.repository.RoleRepository;
import com.telugumoviequiz.telugumoviequizapp.repository.UserRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Collections;
import java.util.Optional;

@Component
public class DataInitializer implements CommandLineRunner {

    private final QuestionRepository questionRepository;
    private final MovieRepository movieRepository;
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final ObjectMapper objectMapper;

    public DataInitializer(QuestionRepository questionRepository, MovieRepository movieRepository,
                           RoleRepository roleRepository, UserRepository userRepository,
                           PasswordEncoder passwordEncoder, ObjectMapper objectMapper) {
        this.questionRepository = questionRepository;
        this.movieRepository = movieRepository;
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.objectMapper = objectMapper;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Starting DataInitializer...");

        // --- 1. Initialize Roles if they don't already exist ---
        if (roleRepository.count() == 0) {
            System.out.println("No roles found in the database. Populating initial role data...");
            roleRepository.save(new Role(ERole.ROLE_USER.name()));
            roleRepository.save(new Role(ERole.ROLE_ADMIN.name()));
            roleRepository.save(new Role(ERole.ROLE_QUIZ_CREATOR.name()));
            System.out.println("Initial roles populated successfully!");
        } else {
            System.out.println("Roles already exist in the database. Skipping role data population.");
        }

        Role userRole = roleRepository.findByName(ERole.ROLE_USER.name())
                                     .orElseThrow(() -> new RuntimeException("Error: User Role not found."));
        Role adminRole = roleRepository.findByName(ERole.ROLE_ADMIN.name())
                                      .orElseThrow(() -> new RuntimeException("Error: Admin Role not found."));
        Role quizCreatorRole = roleRepository.findByName(ERole.ROLE_QUIZ_CREATOR.name())
                                             .orElseThrow(() -> new RuntimeException("Error: Quiz Creator Role not found."));

        // --- 2. Initialize default users if not exists ---
        if (userRepository.count() == 0) {
            System.out.println("No users found in the database. Populating initial user data...");
            User user = new User("user", passwordEncoder.encode("password"), "user@example.com", Collections.singleton(userRole));
            userRepository.save(user);

            Set<Role> adminRoles = new HashSet<>(Arrays.asList(adminRole, userRole));
            User admin = new User("admin", passwordEncoder.encode("adminpass"), "admin@example.com", adminRoles);
            userRepository.save(admin);

            Set<Role> creatorRoles = new HashSet<>(Arrays.asList(quizCreatorRole, userRole));
            User quizCreator = new User("quizcreator", passwordEncoder.encode("quizpass"), "quizcreator@example.com", creatorRoles);
            userRepository.save(quizCreator);
            System.out.println("Initial users populated successfully!");
        } else {
            System.out.println("Users already exist in the database. Skipping user data population.");
        }

        // --- 3. Populate Movies ---
        System.out.println("Checking for existing movies. Count: " + movieRepository.count());
        if (movieRepository.count() > 0) {
            System.out.println("Deleting all existing movies to ensure fresh data.");
            questionRepository.deleteAll(); // Delete questions first due to foreign key constraints if they exist
            movieRepository.deleteAll(); // Then delete movies
            System.out.println("All existing movies and associated questions deleted.");
        }

        System.out.println("Populating new movie data...");
        List<Movie> movies = Arrays.asList(
            new Movie("Og", "https://placehold.co/400x200/5A1C8F/ffffff?text=Og_Poster"),
            new Movie("Devara", "https://placehold.co/400x200/5A1C8F/ffffff?text=Devara_Poster"),
            new Movie("Pushpa", "https://placehold.co/400x200/5A1C8F/ffffff?text=Pushpa_Poster"),
            new Movie("Baahubali", "https://placehold.co/400x200/5A1C8F/ffffff?text=Baahubali_Poster"),
            new Movie("Bigil", "https://placehold.co/400x200/5A1C8F/ffffff?text=Bigil_Poster"),
            new Movie("RRR", "https://placehold.co/400x200/5A1C8F/ffffff?text=RRR_Poster")
        );
        movieRepository.saveAll(movies);
        System.out.println("Initial movies populated successfully! Total movies: " + movieRepository.count());


        // --- 4. Populate Questions ---
        System.out.println("Checking for existing questions. Count: " + questionRepository.count());
        if (questionRepository.count() > 0) {
             // Already handled by deleting questions before movies, but good to be explicit
            System.out.println("Questions exist, will be overwritten by new data.");
        }
        System.out.println("Populating new quiz questions...");

        String questionsJson = """
            [
              {
                "id": "og_q1",
                "movieCategory": "Og",
                "questionText": "Who is the lead actor in the movie 'Og'?",
                "optionA": "Pawan Kalyan",
                "optionB": "Mahesh Babu",
                "optionC": "Prabhas",
                "optionD": "Jr. NTR",
                "correctAnswer": "Pawan Kalyan"
              },
              {
                "id": "og_q2",
                "movieCategory": "Og",
                "questionText": "Who is the director of 'Og'?",
                "optionA": "Trivikram Srinivas",
                "optionB": "Sujeeth",
                "optionC": "Koratala Siva",
                "optionD": "Prashanth Neel",
                "correctAnswer": "Sujeeth"
              },
              {
                "id": "og_q3",
                "movieCategory": "Og",
                "questionText": "Which music director is composing for 'Og'?",
                "optionA": "Anirudh Ravichander",
                "optionB": "Devi Sri Prasad",
                "optionC": "S. Thaman",
                "optionD": "M.M. Keeravani",
                "correctAnswer": "S. Thaman"
              },
              {
                "id": "og_q4",
                "movieCategory": "Og",
                "questionText": "What does 'OG' typically stand for in this movie's context?",
                "optionA": "Our Generation",
                "optionB": "Original Gangster",
                "optionC": "Only God",
                "optionD": "Overseas Gang",
                "correctAnswer": "Original Gangster"
              },
              {
                "id": "og_q5",
                "movieCategory": "Og",
                "questionText": "Which production company is producing 'Og'?",
                "optionA": "Mythri Movie Makers",
                "optionB": "Haarika & Hassine Creations",
                "optionC": "D. V. V. Danayya",
                "optionD": "People Media Factory",
                "correctAnswer": "D. V. V. Danayya"
              },
              {
                "id": "devara_q1",
                "movieCategory": "Devara",
                "questionText": "Who is the lead actor in 'Devara'?",
                "optionA": "Ram Charan",
                "optionB": "Jr. NTR",
                "optionC": "Allu Arjun",
                "optionD": "Nani",
                "correctAnswer": "Jr. NTR"
              },
              {
                "id": "devara_q2",
                "movieCategory": "Devara",
                "questionText": "Who is directing the film 'Devara'?",
                "optionA": "Sukumar",
                "optionB": "Koratala Siva",
                "optionC": "Prashanth Neel",
                "optionD": "Trivikram Srinivas",
                "correctAnswer": "Koratala Siva"
              },
              {
                "id": "devara_q3",
                "movieCategory": "Devara",
                "questionText": "Which actress is starring opposite Jr. NTR in 'Devara'?",
                "optionA": "Pooja Hegde",
                "optionB": "Rashmika Mandanna",
                "optionC": "Janhvi Kapoor",
                "optionD": "Samantha Ruth Prabhu",
                "correctAnswer": "Janhvi Kapoor"
              },
              {
                "id": "devara_q4",
                "movieCategory": "Devara",
                "questionText": "What was the initial working title for 'Devara'?",
                "optionA": "NTR29",
                "optionB": "NTR30",
                "optionC": "NTR31",
                "optionD": "NTR32",
                "correctAnswer": "NTR30"
              },
              {
                "id": "devara_q5",
                "movieCategory": "Devara",
                "questionText": "Which music director is composing music for 'Devara'?",
                "optionA": "Devi Sri Prasad",
                "optionB": "S. Thaman",
                "optionC": "Anirudh Ravichander",
                "optionD": "Mickey J. Meyer",
                "correctAnswer": "Anirudh Ravichander"
              },
              {
                "id": "pushpa_q1",
                "movieCategory": "Pushpa",
                "questionText": "Who plays the character Pushpa Raj in 'Pushpa: The Rise'?",
                "optionA": "Mahesh Babu",
                "optionB": "Allu Arjun",
                "optionC": "Nani",
                "optionD": "Vijay Deverakonda",
                "correctAnswer": "Allu Arjun"
              },
              {
                "id": "pushpa_q2",
                "movieCategory": "Pushpa",
                "questionText": "Who is the director of 'Pushpa: The Rise'?",
                "optionA": "Koratala Siva",
                "optionB": "Sukumar",
                "optionC": "Gowtam Tinnanuri",
                "optionD": "Vamshi Paidipally",
                "correctAnswer": "Sukumar"
              },
              {
                "id": "pushpa_q3",
                "movieCategory": "Pushpa",
                "questionText": "What illegal trade is central to the plot of 'Pushpa: The Rise'?",
                "optionA": "Gold smuggling",
                "optionB": "Red Sandalwood smuggling",
                "optionC": "Drug trafficking",
                "optionD": "Diamond mining",
                "correctAnswer": "Red Sandalwood smuggling"
              },
              {
                "id": "pushpa_q4",
                "movieCategory": "Pushpa",
                "questionText": "Which actress plays Srivalli in 'Pushpa: The Rise'?",
                "optionA": "Pooja Hegde",
                "optionB": "Kajal Aggarwal",
                "optionC": "Rashmika Mandanna",
                "optionD": "Anushka Shetty",
                "correctAnswer": "Rashmika Mandanna"
              },
              {
                "id": "pushpa_q5",
                "movieCategory": "Pushpa",
                "questionText": "Which popular item song from 'Pushpa: The Rise' features Samantha Ruth Prabhu?",
                "optionA": "Saami Saami",
                "optionB": "Srivalli",
                "optionC": "Oo Antava Oo Oo Antava",
                "optionD": "Eyy Bidda Ye Mera Bappa",
                "correctAnswer": "Oo Antava Oo Oo Antava"
              },
              {
                "id": "baahubali_q1",
                "movieCategory": "Baahubali",
                "questionText": "Who directed the 'Baahubali' series?",
                "optionA": "Prashanth Neel",
                "optionB": "S.S. Rajamouli",
                "optionC": "Sandeep Reddy Vanga",
                "optionD": "Koratala Siva",
                "correctAnswer": "S.S. Rajamouli"
              },
              {
                "id": "baahubali_q2",
                "movieCategory": "Baahubali",
                "questionText": "Who played the dual roles of Amarendra Baahubali and Mahendra Baahubali?",
                "optionA": "Rana Daggubati",
                "optionB": "Prabhas",
                "optionC": "Sathyaraj",
                "optionD": "Nassar",
                "correctAnswer": "Prabhas"
              },
              {
                "id": "baahubali_q3",
                "movieCategory": "Baahubali",
                "questionText": "In 'Baahubali: The Beginning', who was the queen mother of Mahishmati?",
                "optionA": "Devasena",
                "optionB": "Anushka Shetty",
                "optionC": "Tamannaah",
                "optionD": "Sivagami",
                "correctAnswer": "Sivagami"
              },
              {
                "id": "baahubali_q4",
                "movieCategory": "Baahubali",
                "questionText": "What is the famous question associated with 'Baahubali: The Conclusion'?",
                "optionA": "Why did Bhallaladeva betray Baahubali?",
                "optionB": "Why did Katappa kill Baahubali?",
                "optionC": "How did Devasena escape?",
                "optionD": "What is the secret of Mahishmati?",
                "correctAnswer": "Why did Katappa kill Baahubali?"
              },
              {
                "id": "baahubali_q5",
                "movieCategory": "Baahubali",
                "questionText": "Which music composer worked on the 'Baahubali' soundtrack?",
                "optionA": "Devi Sri Prasad",
                "optionB": "S. Thaman",
                "optionC": "Anirudh Ravichander",
                "optionD": "M.M. Keeravani",
                "correctAnswer": "M.M. Keeravani"
              },
              {
                "id": "bigil_q1",
                "movieCategory": "Bigil",
                "questionText": "Who is the lead actor in the Tamil movie 'Bigil'?",
                "optionA": "Suriya",
                "optionB": "Vijay",
                "optionC": "Ajith Kumar",
                "optionD": "Dhanush",
                "correctAnswer": "Vijay"
              },
              {
                "id": "bigil_q2",
                "movieCategory": "Bigil",
                "questionText": "Who directed the movie 'Bigil'?",
                "optionA": "Lokesh Kanagaraj",
                "optionB": "Atlee",
                "optionC": "Nelson Dilipkumar",
                "optionD": "Pa. Ranjith",
                "correctAnswer": "Atlee"
              },
              {
                "id": "bigil_q3",
                "movieCategory": "Bigil",
                "questionText": "What sport is central to the plot of 'Bigil'?",
                "optionA": "Cricket",
                "optionB": "Kabaddi",
                "optionC": "Football",
                "optionD": "Basketball",
                "correctAnswer": "Football"
              },
              {
                "id": "bigil_q4",
                "movieCategory": "Bigil",
                "questionText": "Which actress played the female lead in 'Bigil'?",
                "optionA": "Keerthy Suresh",
                "optionB": "Nayanthara",
                "optionC": "Samantha Ruth Prabhu",
                "optionD": "Priya Anand",
                "correctAnswer": "Nayanthara"
              },
              {
                "id": "bigil_q5",
                "movieCategory": "Bigil",
                "questionText": "What dual role did Vijay portray in 'Bigil'?",
                "optionA": "Brothers",
                "optionB": "Friends",
                "optionC": "Father and Son",
                "optionD": "Coach and Player",
                "correctAnswer": "Father and Son"
              },
              {
                "id": "rrr_q1",
                "movieCategory": "RRR",
                "questionText": "Who directed the blockbuster film 'RRR'?",
                "optionA": "Prashanth Neel",
                "optionB": "Sukumar",
                "optionC": "S.S. Rajamouli",
                "optionD": "Vamshi Paidipally",
                "correctAnswer": "S.S. Rajamouli"
              },
              {
                "id": "rrr_q2",
                "movieCategory": "RRR",
                "questionText": "Which two historical figures are the main characters of 'RRR' based on?",
                "optionA": "Bhagat Singh & Subhas Chandra Bose",
                "optionB": "Alluri Sitarama Raju & Komaram Bheem",
                "optionC": "Shivaji & Tipu Sultan",
                "optionD": "Mahatma Gandhi & Jawaharlal Nehru",
                "correctAnswer": "Alluri Sitarama Raju and Komaram Bheem"
              },
              {
                "id": "rrr_q3",
                "movieCategory": "RRR",
                "questionText": "Who plays the role of Alluri Sitarama Raju in 'RRR'?",
                "optionA": "Jr. NTR",
                "optionB": "Ram Charan",
                "optionC": "Ajay Devgn",
                "optionD": "Akshay Kumar",
                "correctAnswer": "Ram Charan"
              },
              {
                "id": "rrr_q4",
                "movieCategory": "RRR",
                "questionText": "Who plays the role of Komaram Bheem in 'RRR'?",
                "optionA": "Ram Charan",
                "optionB": "Jr. NTR",
                "optionC": "Ajay Devgn",
                "optionD": "Varun Tej",
                "correctAnswer": "Jr. NTR"
              },
              {
                "id": "rrr_q5",
                "movieCategory": "RRR",
                "questionText": "What does 'RRR' primarily stand for in the movie's context?",
                "optionA": "Roar, Rise, Revolt",
                "optionB": "Roudram Ranam Rudhiram",
                "optionC": "Rage, Revenge, Redemption",
                "optionD": "Raja, Rani, Roti",
                "correctAnswer": "Roudram Ranam Rudhiram"
              }
            ]
            """;

        List<Question> questions = objectMapper.readValue(questionsJson, new TypeReference<List<Question>>() {});
        questionRepository.saveAll(questions);
        System.out.println("Initial questions populated successfully! Total questions: " + questionRepository.count());
        System.out.println("DataInitializer finished.");
    }
}
