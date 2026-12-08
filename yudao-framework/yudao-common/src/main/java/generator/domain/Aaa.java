package generator.domain;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Data;

/**
 * 
 * @TableName aaa
 */
@Table(name="aaa")
@Data
public class Aaa implements Serializable {
    /**
     * 
     */
    private String memo;

    private static final long serialVersionUID = 1L;
}