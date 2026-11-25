package tosp.plugin.comun.generic.parametrizacao.util;

import java.util.List;

import tosp.foundation.core.cohesivemechanism.colocalizationmanager.CoLocalizationManager;

public class EmapUtil {

    public static String parcialEnumToJSON(Class<?> clazz, List<?> enums, String prCulture) {
        StringBuilder builder = new StringBuilder();
        builder.append("[\"KDEnums\" , [");
        if (clazz.isEnum()) {
            CoLocalizationManager lCoLocalization = new CoLocalizationManager(clazz, prCulture);
            for (int i = 0; i < enums.size(); i++) {
                if (i != 0) {
                    builder.append(",");
                }
                Enum<?> specEnum = (Enum<?>) enums.get(i);
                builder.append("{ \"key\" : " + specEnum.ordinal() + ",");
                builder.append(" \"value\" : \"" + lCoLocalization.getMessage(specEnum.name()).astMessage.toUpperCase() + "\" }");
            }
        }
        builder.append("]]");
        return builder.toString();
    }

    public static String removeMascaraNumericos(String str) {
        return str.replaceAll("\\D", "");
    }
    
    public static String toJSON(Class<?> clazz) {
        StringBuilder builder = new StringBuilder();
        builder.append("[\"KDEnums\" , [");

        if (clazz.isEnum()) {

            @SuppressWarnings("rawtypes")
            Enum[] enums = (Enum[]) clazz.getEnumConstants();

            for (int i = 0; i < enums.length; i++) {
                if (i != 0) {
                    builder.append(",");
                }

                builder.append("{ \"key\" : " + enums[i].ordinal() + ",");
                builder.append(" \"value\" : \"" + enums[i].toString().toUpperCase() + "\" }");
            }
        }
        builder.append("]]");

        return builder.toString();
    }

}
