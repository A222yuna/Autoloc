package tn.esprit.autoloc.config;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.Signature;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/** Tests unitaires de LoggingAspect : l'aspect lit bien le nom de la méthode interceptée. */
@ExtendWith(MockitoExtension.class)
class LoggingAspectTest {

    @Mock
    private JoinPoint joinPoint;

    @Mock
    private Signature signature;

    private final LoggingAspect loggingAspect = new LoggingAspect();

    @BeforeEach
    void setUp() {
        when(joinPoint.getSignature()).thenReturn(signature);
        when(signature.getName()).thenReturn("findAll");
    }

    @Test
    void logBeforeLitLeNomDeLaMethode() {
        loggingAspect.logBefore(joinPoint);

        verify(signature).getName();
    }

    @Test
    void logAfterLitLeNomDeLaMethode() {
        loggingAspect.logAfter(joinPoint);

        verify(signature).getName();
    }
}
