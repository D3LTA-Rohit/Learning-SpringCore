package com.learningspring;

import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class Students {

    private Set<Byte> ids;
    private List<String> names;
    private Map<Byte, String> sports;
    private Properties props;

    public void setIds(Set<Byte> ids) {
        this.ids = ids;
    }

    public void setNames(List<String> names) {
        this.names = names;
    }

    public void setSports(Map<Byte, String> sports) {
        this.sports = sports;
    }

    public void setProps(Properties props) {
        this.props = props;
    }

    @Override
    public String toString() {
        return "Students{"
                + "\n\n\tids=" + ids
                + "\n\n\tnames=" + names
                + "\n\n\tsports=" + sports
                + "\n\n\tprops=" + props
                + "\n\n\tListCLass: " + names.getClass().getName()
                + "\n\n\tSetCLass: " + ids.getClass().getName()
                + "\n\n\tMapCLass: " + sports.getClass().getName()
                + "\n\n\tPropertiesCLass: " + props.getClass().getName()
                + "\n\n}";
    }

}
