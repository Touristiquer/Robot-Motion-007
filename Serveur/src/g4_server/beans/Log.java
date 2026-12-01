/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package g4_server.beans;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Romain Benedetti
 */
@Entity
@Table(name = "t_log")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Log.findAll", query = "SELECT l FROM Log l"),
    @NamedQuery(name = "Log.findByPkId", query = "SELECT l FROM Log l WHERE l.pkId = :pkId"),
    @NamedQuery(name = "Log.findByDateConnexion", query = "SELECT l FROM Log l WHERE l.dateConnexion = :dateConnexion"),
    @NamedQuery(name = "Log.findByDateDeconnexion", query = "SELECT l FROM Log l WHERE l.dateDeconnexion = :dateDeconnexion")})
public class Log implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "Pk_Id")
    private Integer pkId;
    @Basic(optional = false)
    @Column(name = "date_connexion")
    @Temporal(TemporalType.DATE)
    private Date dateConnexion;
    @Basic(optional = false)
    @Column(name = "date_deconnexion")
    private String dateDeconnexion;
    @JoinColumn(name = "Fk_Identification", referencedColumnName = "Pk_Id")
    @ManyToOne(optional = false)
    private Identification fkIdentification;

    public Log() {
    }

    public Log(Integer pkId) {
        this.pkId = pkId;
    }

    public Log(Integer pkId, Date dateConnexion, String dateDeconnexion) {
        this.pkId = pkId;
        this.dateConnexion = dateConnexion;
        this.dateDeconnexion = dateDeconnexion;
    }

    public Integer getPkId() {
        return pkId;
    }

    public void setPkId(Integer pkId) {
        this.pkId = pkId;
    }

    public Date getDateConnexion() {
        return dateConnexion;
    }

    public void setDateConnexion(Date dateConnexion) {
        this.dateConnexion = dateConnexion;
    }

    public String getDateDeconnexion() {
        return dateDeconnexion;
    }

    public void setDateDeconnexion(String dateDeconnexion) {
        this.dateDeconnexion = dateDeconnexion;
    }

    public Identification getFkIdentification() {
        return fkIdentification;
    }

    public void setFkIdentification(Identification fkIdentification) {
        this.fkIdentification = fkIdentification;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (pkId != null ? pkId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Log)) {
            return false;
        }
        Log other = (Log) object;
        if ((this.pkId == null && other.pkId != null) || (this.pkId != null && !this.pkId.equals(other.pkId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "g4_server.Log[ pkId=" + pkId + " ]";
    }
    
}
