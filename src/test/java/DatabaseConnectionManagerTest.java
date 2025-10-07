import org.junit.Test;
public class DatabaseConnectionManagerTest {
    @Test
    public void mayReturnEnrollmentEffected() {
        assert "Executing Database Connection Manager".equals(DatabaseConnectionManager.getInstance().execute());
    }
}