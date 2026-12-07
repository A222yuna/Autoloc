package tn.esprit.autoloc.config;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.Signature;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/** Tests unitaires de ExceptionHandlingAspect : l'exception interceptée est journalisée. */
@ExtendWith(MockitoExtension.class)
class ExceptionHandlingAspectTest {

    @Mock
    private JoinPoint joinPoint;

    @Mock
    private Signature signature;

    private final ExceptionHandlingAspect exceptionHandlingAspect = new ExceptionHandlingAspect();

    @Test
    void logExceptionLitLeNomDeLaMethodeEnErreur() {
        when(joinPoint.getSignature()).thenReturn(signature);
        when(signature.getName()).thenReturn("affecterEmploye");

        exceptionHandlingAspect.logException(joinPoint, new IllegalStateException("Employé non trouvé"));

        verify(signature).getName();
    }
}
