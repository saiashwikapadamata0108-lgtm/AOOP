
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Method;

@Retention(RetentionPolicy.RUNTIME)
@interface HospitalService {
    String value();
}

class Doctor {
    @HospitalService("Patient Consultation")
    public void consultation() {
        System.out.println("Doctor is consulting a patient");
    }

    @HospitalService("Patient Checkup")
    public void checkup() {
        System.out.println("Doctor is checking a patient");
    }
}

public class HospitalInfrastructure {
    public static void main(String[] args) {
        Doctor doctor = new Doctor();

        Method[] methods = doctor.getClass().getDeclaredMethods();

        for (Method method : methods) {
            if (method.isAnnotationPresent(HospitalService.class)) {
                HospitalService service =
                    method.getAnnotation(HospitalService.class);

                System.out.println("Service: " + service.value());

                try {
                    method.invoke(doctor);
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        }
    }
}
