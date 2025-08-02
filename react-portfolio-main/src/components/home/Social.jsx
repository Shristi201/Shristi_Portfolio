import React from "react";
import { FiGithub, FiLinkedin, FiTwitter} from "react-icons/fi";

const Social = () => {
    return (
        <div className="home__social">
            <a href="https://github.com/Shristi201" className="home__social-icon" target="_blank">
                <FiGithub />
            </a>
            <a href="https://www.linkedin.com/in/shristi-jaiswal-576b0a271?" className="home__social-icon" target="_blank">
                <FiLinkedin />
            </a>
            <a href="https://twitter.com/cyphrsylph" className="home__social-icon" target="_blank">
                <FiTwitter />
            </a>
        </div>
    );
}

export default Social;