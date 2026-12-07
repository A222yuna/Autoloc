package tn.esprit.autoloc.config;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/** Tests unitaires de PerformanceAspect : la vraie méthode est exécutée et son résultat retourné. */
@ExtendWith(MockitoExtension.class)
class PerformanceAspectTest {

    @Mock
    private ProceedingJoinPoint joinPoint;

    @Mock
    private Signature signature;

    private final PerformanceAspect performanceAspect = new PerformanceAspect();

    @Test
    void mesurerTempsExecuteLaMethodeEtRetourneSonResultat() throws Throwable {
        when(joinPoint.getSignature()).thenReturn(signature);
        when(signature.getName()).thenReturn("findAll");
        when(joinPoint.proceed()).thenReturn("resultat");

        Object resultat = performanceAspect.mesurerTemps(joinPoint);

        assertEquals("resultat", resultat);
        verify(joinPoint).proceed();
    }
}
